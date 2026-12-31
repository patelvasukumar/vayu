# Vayu

[![Vayu CI](https://github.com/patelvasukumar/vayu/actions/workflows/vayu.yml/badge.svg?branch=mergedBranch)](https://github.com/patelvasukumar/vayu/actions/workflows/vayu.yml)

Vayu is a full-stack Java project built around a small physics simulation. Each **bouncer** is a ball inside a 500 × 500 frame: gravity pulls it down, it bounces off the floor and ceiling, and it loses a little speed on every bounce until it comes to rest.

The server moves every bouncer once a second and saves the new state to the database. Three different clients show the same simulation live:

- a **JSF web app** for managing bouncers and user accounts
- a **React live view** that animates the bouncers on a canvas
- a **JavaFX mobile app** for Android, iOS and desktop from one code base

The application is secured with Jakarta Security (database users, hashed passwords, three roles), available in **English, Hindi and Vietnamese**, and can be shared over the internet straight from a laptop through an **ngrok tunnel**. It runs with one command in **Docker**, runs on **Kubernetes**, and **GitHub Actions** tests every push to the main branch.

![Architecture](vayu.drawio.png)

## Demo

[Watch the demo video](Demo.mp4)

## Team

- Vasu
- Lam
- Kavya

## Features

- **Server-side simulation**: an EJB timer (`AdvanceTime`) runs every second and calls `Bouncer.timeStep()` on every bouncer. Gravity adds 1 to the vertical speed, speed is capped at ±10, and each bounce takes 1 off the speed.
- **RESTful API**: full CRUD on `/resources/bouncers` in JSON, including PATCH for partial updates and proper status codes (201 with a `Location` header, 400, 404, 405).
- **JSF pages**: create, view, edit and list bouncers, plus separate user administration pages for admins.
- **React live view**: signs in with Basic authentication, polls the API every 500 ms and animates the bouncers smoothly on a canvas. Bouncers can be created, edited and deleted from the same page. React and Babel load in the browser, so there is no Node build step.
- **Mobile client**: a JavaFX app built with GluonFX. It signs in, polls the API every second and shows the bouncers as an animated preview and as a list.
- **Security**: users live in the `APPUSER` table with PBKDF2-hashed passwords and are checked by a database identity store. Access depends on the user's group (see [Roles](#roles)). A default `admin` account is created on first start.
- **Three languages**: English, Hindi and Vietnamese through resource bundles, with a language selector on the home page.
- **Survives a database restart**: if the database is not reachable, `AdvanceTime` writes "Database is not ready. Trying again in one second." to the log and tries again, so the simulation continues by itself when the database is back.
- **Tests**: 17 JUnit tests for the movement rules and 15 Selenium browser tests for the pages, the access rules and the language selector.

## Tech stack

| Part | Technology |
|---|---|
| Server | Jakarta EE 10 on GlassFish 7: EJB, JPA, JAX-RS, CDI, Bean Validation, Jakarta Security |
| Database | PostgreSQL 17 in Docker and Kubernetes, or the default GlassFish database without Docker. The app uses `java:comp/DefaultDataSource` in both cases, and the tables are created on first deploy |
| Web UI | Jakarta Faces (Facelets) and React 19 (JSX compiled in the browser by Babel) |
| Mobile | JavaFX 21 and GluonFX for native Android and iOS builds |
| Tests | JUnit 5 and Selenium 4 with Chrome |
| Build | Maven, NetBeans |
| Containers | Docker (two-stage image) and Docker Compose |
| Orchestration | Kubernetes: Deployment, StatefulSet, Services, Secret, persistent volume, readiness probes, memory limits |
| Tunnel | ngrok (Cloudflare Tunnel tried as an alternative) |
| CI | GitHub Actions: runs the unit tests, builds the Docker image and checks that the app starts, on every push |

## Project structure

```
Vayu/
├── vayu-web/            Jakarta EE web application
│   └── src/main/java/com/vayu/web/
│       ├── entity/          Bouncer and AppUser JPA entities
│       ├── business/        EJB facades and the default admin account
│       ├── game/            AdvanceTime: runs the simulation every second
│       ├── rest/            BouncerFacadeREST: the RESTful API
│       └── presentation/    JSF backing beans (bouncers, users, sign-in, language)
├── vayu-mobile/         JavaFX mobile client (Android, iOS, desktop)
├── Dockerfile           Builds the web app and puts it into a GlassFish image
├── docker/              GlassFish database settings used by the Dockerfile
├── compose.yaml         Runs the web app and PostgreSQL with Docker Compose
├── .env.example         Example of the .env file that holds the database password
├── k8s/                 Kubernetes files: namespace.yaml, db.yaml, web.yaml
├── .github/workflows/   vayu.yml: the GitHub Actions workflow
├── ngrok/               start-ngrok.bat: opens an ngrok tunnel to port 8080
├── CloudFlared/         start-tunnel.bat: opens a Cloudflare quick tunnel to port 8080
├── vayu.drawio          Architecture diagram (vayu.drawio.png is the exported image)
└── TunnelImage.png      How the tunnel works
```

## Getting started

There are three ways to run the web application:

| Way | You need |
|---|---|
| [Docker](#run-with-docker-easiest) (easiest) | Git and Docker |
| [Kubernetes](#run-on-kubernetes) | Git and Docker Desktop with Kubernetes turned on |
| [Without Docker](#run-without-docker) | JDK 17, Maven, GlassFish 7 and NetBeans (optional) |

The browser tests also need Chrome, and native mobile builds need Gluon GraalVM.

### Run with Docker (easiest)

You only need Git and Docker. No JDK, Maven or GlassFish.

```bash
git clone https://github.com/patelvasukumar/vayu.git
cd vayu
cp .env.example .env
docker compose up --build
```

Open http://localhost:8080/vayu/ and sign in as `admin` / `admin`.

- Stop: `docker compose down`
- Stop and delete all data: `docker compose down -v`

### Run on Kubernetes

Vayu runs as two pods: one for the web app and one for the database.

```mermaid
flowchart LR
    B[Browser] -->|localhost:8080| SW[Service: web]
    subgraph K[Kubernetes namespace: vayu]
        SW --> W[Web pod<br/>GlassFish]
        W -->|db:5432| SD[Service: db]
        SD --> D[Database pod: db-0<br/>PostgreSQL]
        D --> V[(Volume<br/>1 GB)]
        S[Secret:<br/>vayu-secret] -.-> W
        S -.-> D
    end
```

| File | What it creates |
|---|---|
| `k8s/namespace.yaml` | The namespace `vayu` |
| `k8s/db.yaml` | A Service named `db` and a StatefulSet with one PostgreSQL pod and its volume |
| `k8s/web.yaml` | A Service on port 8080 and a Deployment with one GlassFish pod |

#### 1. Turn on Kubernetes

In Docker Desktop, open **Settings > Kubernetes**, select **Enable Kubernetes**, choose **Kubeadm** (the one used to test these files) and select **Apply**.

On a computer with 8 GB of memory, close other programs first. Port 8080 must be free, so stop the Docker version with `docker compose down`.

#### 2. Build the image

```bash
git clone https://github.com/patelvasukumar/vayu.git
cd vayu
docker build -t vayu:1.1 .
```

#### 3. Save the database password in a Secret

```bash
cp .env.example .env
```

Change the password in `.env` (use only letters and numbers), then run:

```bash
kubectl config use-context docker-desktop
kubectl apply -f k8s/namespace.yaml
kubectl create secret generic vayu-secret -n vayu --from-env-file=.env
```

The `.env` file is in `.gitignore`, so the password never goes to GitHub.

#### 4. Start Vayu

```bash
kubectl apply -f k8s/
kubectl get pods -n vayu --watch
```

When both pods show `1/1` and `Running`, open http://localhost:8080/vayu/ and sign in as `admin` / `admin`.

#### 5. Delete a pod and watch it come back

Keep the `--watch` window open and run these in a second terminal, one at a time:

```bash
kubectl delete pod -l app=web -n vayu
kubectl delete pod db-0 -n vayu
```

Kubernetes starts a new pod each time. In a test on an 8 GB laptop, the web pod was ready again after 23.6 seconds. The database pod came back in about 2 seconds with the same name, the same volume and the same bouncers.

#### Stop

| What you want | Command |
|---|---|
| Stop and keep the data | `kubectl scale deployment/web statefulset/db --replicas=0 -n vayu` |
| Start again | `kubectl scale deployment/web statefulset/db --replicas=1 -n vayu` |
| Delete everything, **including the data** | `kubectl delete namespace vayu` |

#### Why it is built this way

- **Two pods, not one**: the web app can be deleted or updated without stopping the database.
- **StatefulSet for the database**: a new database pod always gets the name `db-0` and the same volume, so the data stays when the pod is deleted.
- **The web pod waits**: an init container checks the database every 2 seconds, and GlassFish starts only when the database answers.
- **Readiness probes**: Kubernetes checks both pods every 5 seconds and sends requests only to a pod that is ready.
- **Memory limits**: 1200 MB for the web pod and 300 MB for the database, so one pod cannot take all the memory.
- **Only one web pod**: `AdvanceTime` runs inside every web pod, so two web pods would move each bouncer twice every second. Keep `replicas: 1`. The `Recreate` strategy also stops the old pod before an update starts the new one.

#### If something does not work

| What you see | What to do |
|---|---|
| `ErrImagePull` or `ImagePullBackOff` | The image is missing. Run `docker build -t vayu:1.1 .` again |
| `CreateContainerConfigError` | The Secret is missing. Do step 3 again |
| The web pod stays at `Init:0/1` | It is waiting for the database. Look at `kubectl logs db-0 -n vayu` |
| `password authentication failed` in the web log | PostgreSQL keeps the password from its first start. Use the old password, or delete the namespace and start again (this deletes the data) |
| `TLS handshake timeout` | The computer is probably out of memory. Close other programs or restart Docker Desktop |

### Run without Docker

1. Open `vayu-web` in NetBeans and run it on GlassFish 7, or build it with `mvn package` and deploy the WAR file from `vayu-web/target`.
2. Open http://localhost:8080/vayu/
3. Sign in as `admin` / `admin`. This account is only created when there are no users yet. Add your own users in the user administration pages and change the admin password, especially before sharing the app through a tunnel.
4. The React live view is at http://localhost:8080/vayu/react/index.html

### Roles

| Group | Access |
|---|---|
| `AdmGroup` | Everything, including user administration |
| `JSFGroup` | Bouncer JSF pages |
| `APIGroup` | RESTful API, React live view and mobile client |

### REST API

Base URL: `http://localhost:8080/vayu/resources/bouncers` (Basic authentication, `APIGroup` or `AdmGroup`)

| Method | Path | What it does |
|---|---|---|
| GET | `/bouncers` | List all bouncers |
| GET | `/bouncers/{id}` | Get one bouncer (404 if it does not exist) |
| GET | `/bouncers/count` | Number of bouncers, as plain text |
| POST | `/bouncers` | Create a bouncer. The body must not contain an id; missing values get defaults. Returns 201 with a `Location` header |
| PATCH | `/bouncers/{id}` | Update only the values that are sent |
| PUT | `/bouncers/{id}` | Replace all values; missing values go back to their defaults |
| PUT | `/bouncers` | Not allowed (405) |
| DELETE | `/bouncers/{id}` | Delete a bouncer (204) |

Example:

```bash
curl -u admin:admin -H "Content-Type: application/json" \
     -d '{"x":250,"y":0,"ySpeed":0,"size":30}' \
     http://localhost:8080/vayu/resources/bouncers
```

### Tests

- Unit tests: `mvn test` in `vayu-web`
- Browser tests (application running, Chrome installed): `mvn verify -DskipITs=false` in `vayu-web`. Add `-Dheadless=true` to hide the browser, or `-DbaseUrl=<address>` to test another server.

### Mobile client

- Desktop: `mvn javafx:run` in `vayu-mobile`
- Android (Linux host with Gluon GraalVM): `mvn -Pandroid gluonfx:build gluonfx:package`
- iOS (macOS host with Xcode and Gluon GraalVM): `mvn -Pios gluonfx:build gluonfx:package`

On the sign-in screen, enter the server address and a user from `APIGroup` or `AdmGroup`:

| Where the app runs | Server address |
|---|---|
| Desktop on the same computer | `http://localhost:8080/vayu` |
| Android emulator | `http://10.0.2.2:8080/vayu` |
| Phone on the same Wi-Fi | `http://<computer's local IP>:8080/vayu` |
| Phone anywhere | The ngrok address, for example `https://your-name.ngrok-free.dev/vayu` |

## Sharing the app over the internet with a tunnel server

![How the tunnel works](TunnelImage.png)

The application runs on a laptop on port 8080. A phone on the same Wi-Fi can reach it through the laptop's local IP address (for example `192.168.1.25:8080`), but someone on a different network cannot. The local IP only exists inside the home network, and when a request arrives from outside, the router drops it because it does not know which device inside the network it is for. Opening a port on the router (port forwarding) can work, but it is often not possible on shared or public Wi-Fi, and it exposes the laptop directly to the internet.

A **tunnel server** solves this:

1. A small program on the laptop (`ngrok` or `cloudflared`) opens an **outgoing** connection to the tunnel provider's server and keeps it open.
2. The provider gives the tunnel a public HTTPS address.
3. When someone opens that address, the request goes to the tunnel server, travels back through the connection the laptop already opened, and reaches GlassFish on `localhost:8080`.

Both sides only make outgoing connections, so no router or firewall settings change, and the public address gets HTTPS automatically.

### ngrok (used in this project)

1. Create a free account at [ngrok.com](https://ngrok.com), download ngrok for Windows and put `ngrok.exe` in the `ngrok` folder.
2. Connect it to your account once: `ngrok config add-authtoken <your-token>` (the token is on the ngrok dashboard).
3. Start the application in GlassFish, then run `ngrok\start-ngrok.bat`. It runs `ngrok http 8080`.
4. ngrok prints a forwarding line such as `https://your-name.ngrok-free.dev -> http://localhost:8080`. Share `https://your-name.ngrok-free.dev/vayu/` for the web app, and use `https://your-name.ngrok-free.dev/vayu` as the server address in the mobile app.

On the free plan, people opening the link in a browser first see an ngrok warning page and need to click **Visit Site**. The mobile app is not affected because it is not a browser.

### Cloudflare Tunnel (tried first)

Download `cloudflared.exe` from Cloudflare into the `CloudFlared` folder and run `CloudFlared\start-tunnel.bat`. It runs `cloudflared tunnel --url http://localhost:8080`, which starts a Cloudflare **quick tunnel**. No account is needed, and it prints a random address such as `https://random-words.trycloudflare.com`.

### Why ngrok instead of cloudflared

| | ngrok (free plan) | cloudflared quick tunnel |
|---|---|---|
| Account | Free account needed | Not needed |
| Address | One fixed address per account (`something.ngrok-free.dev`) that stays the same after every restart | A new random `trycloudflare.com` address every time it starts |
| Choosing your own name | Paid plans only | Needs a named tunnel, a Cloudflare account and your own domain |
| Browser warning page | Yes | No |

The address was the deciding point. With cloudflared, every stop and restart produced a new URL. During a demo the new link had to be shared again, the server address in the mobile app had to be typed again, and anyone holding the old link could no longer reach the app. ngrok's free plan gives one address that stays the same no matter how many times the tunnel restarts, so the link only has to be shared once. The trade-off is that ngrok picks the name, and choosing a custom one needs a paid plan.
