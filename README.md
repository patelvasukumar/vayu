# Vayu

A Jakarta EE application that simulates bouncing objects, secured with Jakarta Security and available in English, Hindi and Vietnamese, with a React live view and a JavaFX mobile client.

| Folder | Contents |
|---|---|
| `bouncer-vasu` | Jakarta EE 10 web application for GlassFish 7: JSF pages, RESTful API, React page, JUnit and Selenium tests |
| `vayu-mobile` | JavaFX mobile client (one code base for Android, iOS and desktop) built with GluonFX |

## Web application

1. Open `bouncer-vasu` in NetBeans and run it on GlassFish 7.
2. Browse to http://localhost:8080/bouncer-vasu/ and sign in to the user administration as `admin` / `admin` (created on first start).
3. The React live view is at http://localhost:8080/bouncer-vasu/react/index.html

| Group | Access |
|---|---|
| `AdmGroup` | Everything, including user administration |
| `JSFGroup` | Bouncer JSF pages |
| `APIGroup` | RESTful API, React page, mobile client |

## Tests

- Unit tests: `mvn test` in `bouncer-vasu`
- Browser tests (application running, Chrome installed): `mvn verify` in `bouncer-vasu`, add `-Dheadless=true` to hide the browser

## Mobile client

- Desktop: `mvn javafx:run` in `vayu-mobile`
- Android (Linux host with Gluon GraalVM): `mvn -Pandroid gluonfx:build gluonfx:package`
- iOS (macOS host with Xcode and Gluon GraalVM): `mvn -Pios gluonfx:build gluonfx:package`
