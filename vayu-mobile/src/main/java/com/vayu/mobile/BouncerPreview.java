/*
 * BouncerPreview.java
 * Draws the bouncers on a canvas and moves them smoothly.
 */

package com.vayu.mobile;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javafx.animation.AnimationTimer;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;

final class BouncerPreview extends Pane {

    private static final double FRAME = 500;
    private static final double PADDING = 40;
    private static final double SMOOTHING = 0.15;

    private final Canvas canvas = new Canvas();
    private final Map<Long, double[]> shown = new HashMap<>();
    private final AnimationTimer timer;
    private List<BouncerInfo> targets = List.of();

    /**
     * Creates the canvas and the timer that draws each frame.
     */
    BouncerPreview() {
        getStyleClass().add("preview");
        getChildren().add(canvas);
        timer = new AnimationTimer() {
            /**
             * Draws a new frame.
             */
            @Override
            public void handle(long now) {
                draw();
            }
        };
    }

    /**
     * Sets the latest bouncers to draw.
     */
    void show(List<BouncerInfo> bouncers) {
        targets = List.copyOf(bouncers);
    }

    /**
     * Starts the animation.
     */
    void start() {
        timer.start();
    }

    /**
     * Stops the animation.
     */
    void stop() {
        timer.stop();
    }

    /**
     * Keeps the canvas square and in the middle.
     */
    @Override
    protected void layoutChildren() {
        double side = Math.min(getWidth(), getHeight());
        canvas.setWidth(side);
        canvas.setHeight(side);
        canvas.relocate((getWidth() - side) / 2, (getHeight() - side) / 2);
    }

    /**
     * Makes the preview as tall as it is wide.
     */
    @Override
    protected double computePrefHeight(double width) {
        return width > 0 ? width : 300;
    }

    /**
     * Draws the frame and each bouncer at its position and size.
     */
    private void draw() {
        GraphicsContext g = canvas.getGraphicsContext2D();
        double side = canvas.getWidth();
        g.clearRect(0, 0, side, canvas.getHeight());
        if (side <= 0) {
            return;
        }
        double scale = side / (FRAME + PADDING * 2);
        g.save();
        g.scale(scale, scale);

        g.setFill(Color.web("#f7f9fc"));
        g.fillRect(PADDING, PADDING, FRAME, FRAME);
        g.setStroke(Color.web("#c5cedb"));
        g.setLineWidth(2);
        g.strokeRect(PADDING, PADDING, FRAME, FRAME);
        g.setStroke(Color.web("#29335c"));
        g.setLineWidth(5);
        g.strokeLine(PADDING, PADDING + FRAME, PADDING + FRAME, PADDING + FRAME);

        Set<Long> present = new HashSet<>();
        g.setFont(Font.font(22));
        g.setTextAlign(TextAlignment.CENTER);
        for (BouncerInfo bouncer : targets) {
            present.add(bouncer.id());
            double[] previous = shown.getOrDefault(bouncer.id(),
                    new double[] {bouncer.x(), bouncer.y(), bouncer.size()});
            double[] next = {
                previous[0] + (bouncer.x() - previous[0]) * SMOOTHING,
                previous[1] + (bouncer.y() - previous[1]) * SMOOTHING,
                previous[2] + (bouncer.size() - previous[2]) * SMOOTHING
            };
            shown.put(bouncer.id(), next);

            double radius = Math.max(next[2] / 2, 3);
            g.setFill(BouncerColors.forId(bouncer.id()));
            g.fillOval(PADDING + next[0] - radius, PADDING + next[1] - radius, radius * 2, radius * 2);
            g.setFill(Color.web("#1b1f24"));
            g.fillText("#" + bouncer.id(), PADDING + next[0], PADDING + next[1] - radius - 6);
        }
        shown.keySet().retainAll(present);
        g.restore();
    }
}
