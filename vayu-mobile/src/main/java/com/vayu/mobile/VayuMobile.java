/*
 * VayuMobile.java
 * Main class of the mobile app. The user signs in and sees the live list of bouncers
 * with their position and size.
 */

package com.vayu.mobile;

import java.io.IOException;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Circle;
import javafx.stage.Screen;
import javafx.stage.Stage;

public class VayuMobile extends Application {

    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("HH:mm:ss");
    private static final long POLL_SECONDS = 1;

    private final ObservableList<BouncerInfo> bouncers = FXCollections.observableArrayList();

    private Scene scene;
    private BouncerClient client;
    private ScheduledExecutorService poller;
    private BouncerPreview preview;
    private Label countLabel;
    private Label statusLabel;
    private String lastServer = defaultServerUrl();
    private String lastUsername = "";

    /**
     * Opens the app window and shows the sign in screen.
     */
    @Override
    public void start(Stage stage) {
        scene = new Scene(new Region(), sceneWidth(), sceneHeight());
        scene.getStylesheets().add(VayuMobile.class.getResource("styles.css").toExternalForm());
        showLogin("");
        stage.setTitle("Vayu Bouncers");
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Stops checking for updates when the app closes.
     */
    @Override
    public void stop() {
        stopPolling();
    }

    /**
     * Shows the sign in screen with an optional error message.
     */
    private void showLogin(String message) {
        stopPolling();
        client = null;
        countLabel = null;
        statusLabel = null;
        bouncers.clear();

        Label title = new Label("Vayu");
        title.getStyleClass().add("title");
        Label subtitle = new Label("Live bouncer positions");
        subtitle.getStyleClass().add("subtitle");

        TextField server = new TextField(lastServer);
        server.setId("serverField");
        server.setPromptText("http://192.168.1.20:8080/bouncer-vasu");
        TextField username = new TextField(lastUsername);
        username.setId("usernameField");
        username.setPromptText("apiuser");
        PasswordField password = new PasswordField();
        password.setId("passwordField");

        Label error = new Label(message);
        error.setId("loginMessage");
        error.getStyleClass().add("error");
        error.setWrapText(true);
        error.setVisible(!message.isEmpty());
        error.managedProperty().bind(error.visibleProperty());

        Button connect = new Button("Sign in");
        connect.setId("signInButton");
        connect.setDefaultButton(true);
        connect.setMaxWidth(Double.MAX_VALUE);
        connect.setOnAction(event -> {
            if (server.getText().isBlank() || username.getText().isBlank() || password.getText().isEmpty()) {
                error.setText("Enter the server, username and password.");
                error.setVisible(true);
                return;
            }
            lastServer = server.getText().trim();
            lastUsername = username.getText().trim();
            connect.setDisable(true);
            connect.setText("Signing in...");
            error.setVisible(false);
            signIn(new BouncerClient(lastServer, lastUsername, password.getText()), error, connect);
        });

        VBox form = new VBox(8,
                title, subtitle, spacer(12),
                fieldLabel("Server"), server,
                fieldLabel("Username"), username,
                fieldLabel("Password"), password,
                error, spacer(8), connect);
        form.getStyleClass().add("card");
        form.setMaxWidth(420);

        VBox root = new VBox(form);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(20));
        root.getStyleClass().add("screen");
        show(root);
    }

    /**
     * Tries to sign in and opens the bouncer list if it works.
     */
    private void signIn(BouncerClient candidate, Label error, Button connect) {
        Thread worker = new Thread(() -> {
            try {
                List<BouncerInfo> first = candidate.fetchBouncers();
                Platform.runLater(() -> {
                    client = candidate;
                    showBouncers();
                    update(first);
                    startPolling();
                });
            } catch (IOException | RuntimeException e) {
                Platform.runLater(() -> {
                    error.setText(e.getMessage());
                    error.setVisible(true);
                    connect.setDisable(false);
                    connect.setText("Sign in");
                });
            }
        }, "sign-in");
        worker.setDaemon(true);
        worker.start();
    }

    /**
     * Shows the screen with the bouncer list and the preview.
     */
    private void showBouncers() {
        Label title = new Label("Bouncers");
        title.getStyleClass().add("heading");
        countLabel = new Label();
        countLabel.setId("countLabel");
        countLabel.getStyleClass().add("subtitle");
        VBox titles = new VBox(2, title, countLabel);

        Region grow = new Region();
        HBox.setHgrow(grow, Priority.ALWAYS);
        Button signOut = new Button("Sign out");
        signOut.setId("signOutButton");
        signOut.getStyleClass().add("secondary");
        signOut.setOnAction(event -> showLogin(""));
        HBox header = new HBox(10, titles, grow, signOut);
        header.setAlignment(Pos.CENTER_LEFT);

        preview = new BouncerPreview();
        preview.setMinHeight(180);

        ListView<BouncerInfo> list = new ListView<>(bouncers);
        list.setId("bouncerList");
        list.setCellFactory(view -> new BouncerCell());
        list.setPlaceholder(new Label("No bouncers yet."));
        VBox.setVgrow(list, Priority.ALWAYS);

        statusLabel = new Label();
        statusLabel.setId("statusLabel");
        statusLabel.getStyleClass().add("status");
        statusLabel.setWrapText(true);

        VBox root = new VBox(12, header, preview, list, statusLabel);
        root.setPadding(new Insets(16));
        root.getStyleClass().add("screen");
        show(root);
        preview.start();
    }

    /**
     * Shows the latest bouncers and the time of the update.
     */
    private void update(List<BouncerInfo> latest) {
        bouncers.setAll(latest);
        preview.show(latest);
        countLabel.setText(latest.size() + (latest.size() == 1 ? " bouncer" : " bouncers")
                + " · " + client.username());
        statusLabel.getStyleClass().remove("error");
        statusLabel.setText("Updated " + LocalTime.now().format(TIME));
    }

    /**
     * Starts asking the server for the bouncers every second.
     */
    private void startPolling() {
        if (poller != null) {
            poller.shutdownNow();
        }
        BouncerClient current = client;
        poller = Executors.newSingleThreadScheduledExecutor(task -> {
            Thread thread = new Thread(task, "bouncer-poller");
            thread.setDaemon(true);
            return thread;
        });
        poller.scheduleWithFixedDelay(() -> poll(current), POLL_SECONDS, POLL_SECONDS, TimeUnit.SECONDS);
    }

    /**
     * Gets the bouncers once and updates the screen or shows the problem.
     */
    private void poll(BouncerClient current) {
        try {
            List<BouncerInfo> latest = current.fetchBouncers();
            Platform.runLater(() -> {
                if (client == current && countLabel != null) {
                    update(latest);
                }
            });
        } catch (ApiException e) {
            Platform.runLater(() -> {
                if (client != current) {
                    return;
                }
                if (e.isAccessProblem()) {
                    showLogin(e.getMessage());
                } else {
                    showProblem(e.getMessage());
                }
            });
        } catch (IOException | RuntimeException e) {
            Platform.runLater(() -> {
                if (client == current) {
                    showProblem("Connection problem: " + e.getMessage());
                }
            });
        }
    }

    /**
     * Shows an error message on the bouncer screen.
     */
    private void showProblem(String message) {
        if (statusLabel == null) {
            return;
        }
        if (!statusLabel.getStyleClass().contains("error")) {
            statusLabel.getStyleClass().add("error");
        }
        statusLabel.setText(message);
    }

    /**
     * Stops asking the server for updates.
     */
    private void stopPolling() {
        if (poller != null) {
            poller.shutdownNow();
            poller = null;
        }
        if (preview != null) {
            preview.stop();
        }
    }

    /**
     * Puts a new screen in the window.
     */
    private void show(Parent root) {
        scene.setRoot(root);
    }

    /**
     * Creates a label for a form field.
     */
    private static Label fieldLabel(String text) {
        Label label = new Label(text);
        label.getStyleClass().add("field-label");
        return label;
    }

    /**
     * Creates an empty space with the given height.
     */
    private static Region spacer(double height) {
        Region region = new Region();
        region.setMinHeight(height);
        return region;
    }

    /**
     * Returns true if the app runs on Android or iOS.
     */
    private static boolean isMobile() {
        String platform = System.getProperty("javafx.platform", "desktop");
        return "android".equals(platform) || "ios".equals(platform);
    }

    /**
     * Returns the window width. On a phone it uses the full screen.
     */
    private static double sceneWidth() {
        if (isMobile()) {
            Rectangle2D bounds = Screen.getPrimary().getVisualBounds();
            return bounds.getWidth();
        }
        return 400;
    }

    /**
     * Returns the window height. On a phone it uses the full screen.
     */
    private static double sceneHeight() {
        if (isMobile()) {
            Rectangle2D bounds = Screen.getPrimary().getVisualBounds();
            return bounds.getHeight();
        }
        return 760;
    }

    /**
     * Returns the default server address. The Android emulator uses 10.0.2.2.
     */
    private static String defaultServerUrl() {
        String platform = System.getProperty("javafx.platform", "desktop");
        if ("android".equals(platform)) {
            return "http://10.0.2.2:8080/bouncer-vasu";
        }
        return "http://localhost:8080/bouncer-vasu";
    }

    private static final class BouncerCell extends ListCell<BouncerInfo> {

        private final Circle dot = new Circle(9);
        private final Label name = new Label();
        private final Label position = new Label();
        private final HBox layout;

        BouncerCell() {
            name.getStyleClass().add("cell-title");
            position.getStyleClass().add("cell-detail");
            layout = new HBox(12, dot, new VBox(2, name, position));
            layout.setAlignment(Pos.CENTER_LEFT);
        }

        /**
         * Shows the color, id, position, size and speed of one bouncer in the list.
         */
        @Override
        protected void updateItem(BouncerInfo bouncer, boolean empty) {
            super.updateItem(bouncer, empty);
            if (empty || bouncer == null) {
                setGraphic(null);
                setText(null);
                return;
            }
            dot.setFill(BouncerColors.forId(bouncer.id()));
            name.setText("Bouncer #" + bouncer.id());
            position.setText("x " + bouncer.x() + "   y " + bouncer.y() + "   size " + bouncer.size()
                    + "   speed " + bouncer.ySpeed());
            setText(null);
            setGraphic(layout);
        }
    }

    /**
     * Starts the app.
     */
    public static void main(String[] args) {
        launch(args);
    }
}
