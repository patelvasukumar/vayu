<p align="center">
  <img src="docs/images/banner.png" alt="Vayu. A live physics simulation in Java with three clients: web app, React view and mobile app. By Vasu, Lam and Kavya." width="100%">
</p>

<h1 align="center">Vayu</h1>

<p align="center">
  <b>A live physics simulation in Java, with three clients.</b><br>
  The server moves the balls. A web app, a React view and a mobile app show them.
</p>

<p align="center">
  <a href="https://github.com/patelvasukumar/vayu/actions/workflows/vayu.yml"><img alt="Vayu CI" src="https://github.com/patelvasukumar/vayu/actions/workflows/vayu.yml/badge.svg?branch=mergedBranch"></a>
  <img alt="Java 17" src="https://img.shields.io/badge/Java-17-0F1A2C">
  <img alt="Jakarta EE 10" src="https://img.shields.io/badge/Jakarta_EE-10-1F5F8B">
  <img alt="React 19" src="https://img.shields.io/badge/React-19-0F1A2C">
  <img alt="JavaFX 21" src="https://img.shields.io/badge/JavaFX-21-1F5F8B">
  <img alt="PostgreSQL 17" src="https://img.shields.io/badge/PostgreSQL-17-0F1A2C">
  <img alt="Runs on Docker and Kubernetes" src="https://img.shields.io/badge/runs_on-Docker_%7C_Kubernetes-1F5F8B">
</p>

<p align="center">
  <a href="https://vasupatel.vercel.app/assets/video/vayu-demo.mp4"><b>Demo video</b></a> &nbsp;|&nbsp;
  <a href="#the-story-in-five-parts"><b>The story in five parts</b></a> &nbsp;|&nbsp;
  <a href="#run-it"><b>Run it</b></a> &nbsp;|&nbsp;
  <a href="https://vasupatel.vercel.app/#projects"><b>Portfolio</b></a>
</p>

## What is it?

Each **bouncer** is a ball in a 500 × 500 frame. Gravity pulls it down, it hits the floor, and every bounce is lower than the last one, until it stops.

- The **server** moves every ball once a second and saves it in the database.
- **Three clients** show the same simulation: a JSF web app, a React live view, and a JavaFX mobile app for Android, iOS and desktop.
- Every user **signs in**, and the role decides what the user can open.
- It runs on a laptop, in **Docker**, on a cloud server and on **Kubernetes**.

*Vayu* (वायु) is the Sanskrit word for wind.

<table>
  <tr>
    <td width="64%" valign="top"><img src="docs/images/live-view.gif" alt="The React live view. Five balls fall, hit the floor and bounce lower each time, while the table shows their position and speed." width="100%"><br><b>React live view.</b> The balls move and the table changes with them. Played 4 times faster.</td>
    <td width="36%" valign="top"><img src="docs/images/phone-app.gif" alt="A hand holds an Android phone with the Vayu app. Three balls fall and bounce in the frame, and the list changes with their position and speed." width="100%"><br><b>Mobile app.</b> The same simulation on an Android phone. The balls bounce and the list changes with them. Shown 10 times faster.</td>
  </tr>
</table>

<p align="center">
  <img src="docs/images/system-overview.png" alt="System overview. The JSF web app, the React live view and the JavaFX mobile app talk to one GlassFish 7 server. The server checks the sign-in, moves every ball once a second and saves it in PostgreSQL 17. It has run on a laptop with ngrok, in Docker, on Azure and on Kubernetes." width="820">
</p>

## The story in five parts

The app worked on one laptop. Then every answer brought a new question.

<table>
  <tr>
    <td width="20%" valign="top"><a href="https://vasupatel.vercel.app/assets/video/vayu-demo.mp4"><img src="docs/images/part-1-ngrok.gif" alt="One link, any phone. Vayu on an Android phone, opened through a public link" width="100%"></a><br><b>1. ngrok</b><br>How can a phone on another network open it?<br><br>With a tunnel. One public link, no router settings.<br><br><a href="https://vasupatel.vercel.app/assets/video/vayu-demo.mp4">Video</a> &nbsp;·&nbsp; <a href="https://www.linkedin.com/feed/update/urn:li:activity:7536870453915607040/">Post</a></td>
    <td width="20%" valign="top"><a href="https://vasupatel.vercel.app/assets/video/vayu-docker.mp4"><img src="docs/images/part-2-docker.gif" alt="Poster: It works on any machine. A laptop with Vayu and a Docker container" width="100%"></a><br><b>2. Docker</b><br>How can another person run it?<br><br>With one command. The database is included.<br><br><a href="https://vasupatel.vercel.app/assets/video/vayu-docker.mp4">Video</a> &nbsp;·&nbsp; <a href="https://www.linkedin.com/feed/update/urn:li:activity:7542674320288808960/">Post</a></td>
    <td width="20%" valign="top"><a href="https://vasupatel.vercel.app/assets/video/vayu-azure.mp4"><img src="docs/images/part-3-azure.gif" alt="Poster: Laptop closed, app still running. An Azure server and a phone" width="100%"></a><br><b>3. Azure</b><br>What if the laptop is closed?<br><br>A Linux server keeps it online, with HTTPS.<br><br><a href="https://vasupatel.vercel.app/assets/video/vayu-azure.mp4">Video</a> &nbsp;·&nbsp; <a href="https://www.linkedin.com/feed/update/urn:li:activity:7543114133618184192/">Post</a></td>
    <td width="20%" valign="top"><a href="https://vasupatel.vercel.app/assets/video/vayu-github-actions.mp4"><img src="docs/images/part-4-github-actions.gif" alt="Poster: I broke Vayu. GitHub caught it. Failed in 14 seconds, 10 of 17 tests failed" width="100%"></a><br><b>4. GitHub Actions</b><br>Did a change break something?<br><br>Gravity was broken on purpose. The check was red in 14 seconds.<br><br><a href="https://vasupatel.vercel.app/assets/video/vayu-github-actions.mp4">Video</a> &nbsp;·&nbsp; <a href="https://www.linkedin.com/feed/update/urn:li:activity:7544028312507990016/">Post</a></td>
    <td width="20%" valign="top"><a href="https://vasupatel.vercel.app/assets/video/vayu-kubernetes.mp4"><img src="docs/images/part-5-kubernetes.gif" alt="Poster: I deleted my own app. 23.6 seconds later, it was back" width="100%"></a><br><b>5. Kubernetes</b><br>Who starts it again after a crash?<br><br>Kubernetes. The app was back in 23.6 seconds.<br><br><a href="https://vasupatel.vercel.app/assets/video/vayu-kubernetes.mp4">Video</a> &nbsp;·&nbsp; <a href="https://www.linkedin.com/feed/update/urn:li:activity:7544315777559019520/">Post</a></td>
  </tr>
</table>

Click a picture to watch the video.

<details id="run-it" name="run-it">
<summary><h2>Run it with one command</h2> &nbsp;·&nbsp; click to open</summary>
<br>

You need only Git and Docker. No Java, Maven or GlassFish.

```bash
git clone https://github.com/patelvasukumar/vayu.git
cd vayu
cp .env.example .env
docker compose up --build
```

1. Open http://localhost:8080/vayu/react/index.html
2. Sign in as `admin` / `admin`.
3. Press **Create**. Your first ball starts to fall.

The home page is http://localhost:8080/vayu/. Change the admin password before you share the app with other people.

<details name="run-it">
<summary><b>Close this section</b> ▲</summary>

Still open? Your browser is an older one. [Go to the title](#run-it) and click it.

</details>
</details>

## Read more

**Click a title to open it.** At the end of each part, click **Close this section** ▲.

<details id="part-1" name="part-1">
<summary><b>1. What it does</b> &nbsp;·&nbsp; features in one table</summary>
<br>

| Feature | What happens |
|---|---|
| **Simulation on the server** | A timer runs every second. It reads every ball, moves it one step and saves it. |
| **REST API** | Create, read, change and delete bouncers with JSON. `PATCH` changes only the values you send. |
| **JSF pages** | Create, view, edit, list and delete bouncers. Admins also manage the users. |
| **React live view** | Reads the API every 0.5 second and moves the balls smoothly on a canvas. You can also create, edit and delete bouncers there. |
| **Mobile app** | Reads the API every second. It shows a moving picture and a list with position, size and speed. |
| **Sign-in and roles** | Users are in the database, and passwords are saved as PBKDF2 hashes. Each role opens only its own pages. |
| **Three languages** | English, Hindi and Vietnamese on the home page, the user pages and the **Create Bouncer** page, with its error messages. |
| **Database restart** | If the database is down, the timer tries again every second. The balls continue when the database is back. |
| **Tests** | 17 unit tests for the movement rules and 15 browser tests for pages, roles and languages. |

<details name="part-1">
<summary><b>Close this section</b> ▲</summary>

Still open? Your browser is an older one. [Go to the title](#part-1) and click it.

</details>
</details>

<details id="part-2" name="part-2">
<summary><b>2. How it works</b> &nbsp;·&nbsp; the movement rules and two diagrams</summary>
<br>

#### One step of one ball

`AdvanceTime` runs every second and calls `timeStep()` on every bouncer.

```mermaid
flowchart TD
    A[Every second] --> B{{On the floor with speed 0?}}
    B -- Yes --> Z[It stays there]
    B -- No --> C[Gravity: add 1 to the speed, 10 at most]
    C --> D[Move the ball by its speed]
    D --> E{{Did it hit the floor or the ceiling?}}
    E -- No --> S[Save it in the database]
    E -- Yes --> F[Turn around and lose 1 speed]
    F --> S
```

These small rules are enough for a ball that falls, bounces and comes to rest:

<p align="center"><img src="docs/images/one-ball.png" alt="Line chart of one ball dropped from the top. It reaches its top speed of 10 pixels a second after 10 seconds, hits the floor after 55 seconds, then bounces 36, 21, 10 and 3 pixels high and stops after 100 seconds." width="860"></p>

#### How the parts talk

The clients never move a ball. They only ask the server where it is, so every client shows the same simulation.

```mermaid
sequenceDiagram
    participant R as React view
    participant M as Mobile app
    participant S as GlassFish server
    participant D as Database
    loop Every second
        S->>D: Read all bouncers
        S->>D: Save the new positions
    end
    loop Every 0.5 second
        R->>S: GET /resources/bouncers
        S-->>R: JSON list
    end
    loop Every second
        M->>S: GET /resources/bouncers
        S-->>M: JSON list
    end
```

The server moves a ball only once a second. Between two answers, the React view and the mobile app slide each ball toward its new place, so the movement looks smooth.

<details name="part-2">
<summary><b>Close this section</b> ▲</summary>

Still open? Your browser is an older one. [Go to the title](#part-2) and click it.

</details>
</details>

<details id="part-3" name="part-3">
<summary><b>3. Sign-in and roles</b> &nbsp;·&nbsp; who can open what</summary>
<br>

| Group | What the user can open |
|---|---|
| `AdmGroup` | Everything, including the user pages |
| `JSFGroup` | The bouncer pages of the web app |
| `APIGroup` | The REST API, the React live view and the mobile app |
| `GuestGroup` | Only the home page |

- On the first start the app creates one user: `admin` / `admin`. It does this only when there are no users.
- Admins add users and change passwords in the user pages.
- The app uses Basic authentication, so the browser, React and the mobile app all sign in the same way. Use HTTPS when the app is on the internet. ngrok and the Azure setup below both give you HTTPS.

<details name="part-3">
<summary><b>Close this section</b> ▲</summary>

Still open? Your browser is an older one. [Go to the title](#part-3) and click it.

</details>
</details>

<details id="part-4" name="part-4">
<summary><b>4. REST API</b> &nbsp;·&nbsp; all requests and an example</summary>
<br>

Address: `http://localhost:8080/vayu/resources/bouncers`. Sign in with a user from `APIGroup` or `AdmGroup`.

| Method | Path | What it does |
|---|---|---|
| GET | `/bouncers` | All bouncers |
| GET | `/bouncers/{id}` | One bouncer, or 404 |
| GET | `/bouncers/count` | How many bouncers there are, as plain text |
| POST | `/bouncers` | Creates a bouncer and answers 201 with a `Location` header. Do not send an id. Missing values get defaults |
| PATCH | `/bouncers/{id}` | Changes only the values you send |
| PUT | `/bouncers/{id}` | Replaces all values. Missing values go back to the defaults |
| PUT | `/bouncers` | Not allowed, 405 |
| DELETE | `/bouncers/{id}` | Deletes a bouncer and answers 204 |

**Create a ball at the top of the frame:**

```bash
curl -u admin:admin -H "Content-Type: application/json" \
     -d '{"x":250,"y":0,"ySpeed":0,"size":30}' \
     http://localhost:8080/vayu/resources/bouncers
```

| Value | Range | Default |
|---|---|---|
| `x` | 0 to 500 | 0 |
| `y` | 0 (top) to 500 (floor) | 0 |
| `ySpeed` | -10 (up) to 10 (down) | 0 |
| `size` | 1 or more | 30 |

<details name="part-4">
<summary><b>Close this section</b> ▲</summary>

Still open? Your browser is an older one. [Go to the title](#part-4) and click it.

</details>
</details>

<details id="part-5" name="part-5">
<summary><b>5. Run it with Docker</b> &nbsp;·&nbsp; what the command does, stop and clean up</summary>
<br>

`docker compose up --build` starts two containers:

- **db:** PostgreSQL 17. The data is in a volume, so it stays when the container is deleted.
- **web:** GlassFish 7 with Vayu. It waits until the database is healthy.

The `Dockerfile` has two stages. The first stage builds the app with Maven. The second stage copies only the finished app into the GlassFish image, together with the PostgreSQL driver.

| What you want | Command |
|---|---|
| Start in the background | `docker compose up -d --build` |
| See the log | `docker compose logs -f web` |
| Stop and keep the data | `docker compose down` |
| Stop and **delete all data** | `docker compose down -v` |

**The password:** `.env` holds the database password and is in `.gitignore`, so it does not go to GitHub. Use only letters and numbers in it.

**Skip the big video:** the repository has a 93 MB demo video in Git LFS. To clone without it:

```powershell
# Windows PowerShell
$env:GIT_LFS_SKIP_SMUDGE = "1"
git clone https://github.com/patelvasukumar/vayu.git
```

<details name="part-5">
<summary><b>Close this section</b> ▲</summary>

Still open? Your browser is an older one. [Go to the title](#part-5) and click it.

</details>
</details>

<details id="part-6" name="part-6">
<summary><b>6. Run it on Kubernetes</b> &nbsp;·&nbsp; two pods, step by step</summary>
<br>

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

**1. Turn on Kubernetes**

In Docker Desktop, open **Settings > Kubernetes**, select **Enable Kubernetes**, choose **Kubeadm** (these files were tested with it) and select **Apply**.

On a computer with 8 GB of memory, close other programs first. Port 8080 must be free, so stop the Docker version with `docker compose down`.

**2. Build the image**

```bash
git clone https://github.com/patelvasukumar/vayu.git
cd vayu
docker build -t vayu:1.1 .
```

**3. Save the database password in a Secret**

```bash
cp .env.example .env
```

Change the password in `.env` (only letters and numbers), then run:

```bash
kubectl config use-context docker-desktop
kubectl apply -f k8s/namespace.yaml
kubectl create secret generic vayu-secret -n vayu --from-env-file=.env
```

**4. Start Vayu**

```bash
kubectl apply -f k8s/
kubectl get pods -n vayu --watch
```

When both pods show `1/1` and `Running`, open http://localhost:8080/vayu/ and sign in as `admin` / `admin`.

**5. Delete a pod and watch it come back**

Keep the `--watch` window open. Run these in a second terminal, one at a time:

```bash
kubectl delete pod -l app=web -n vayu
kubectl delete pod db-0 -n vayu
```

Kubernetes starts a new pod each time. In a test on a laptop with 8 GB of memory, the web pod was ready again after **23.6 seconds**. The database pod came back in about 2 seconds, with the same name, the same volume and the same bouncers.

**Stop and start**

| What you want | Command |
|---|---|
| Stop and keep the data | `kubectl scale deployment/web statefulset/db --replicas=0 -n vayu` |
| Start again | `kubectl scale deployment/web statefulset/db --replicas=1 -n vayu` |
| **Delete everything, and the data** | `kubectl delete namespace vayu` |

**Why it is built this way**

- **Two pods, not one.** The web app can be deleted or updated while the database keeps running.
- **StatefulSet for the database.** A new database pod always gets the name `db-0` and the same volume, so the data stays.
- **The web pod waits.** A small init container checks the database every 2 seconds. GlassFish starts only when the database answers.
- **Readiness probes.** Kubernetes checks both pods every 5 seconds and sends requests only to a pod that is ready.
- **Memory limits.** 1200 MB for the web pod and 300 MB for the database, so one pod cannot take all the memory.
- **Only one web pod.** The timer runs inside the web pod, so two web pods would move each ball twice every second. Keep `replicas: 1`. The `Recreate` strategy also stops the old pod before an update starts the new one.

**If something does not work**

| What you see | What to do |
|---|---|
| `ErrImagePull` or `ImagePullBackOff` | The image is missing. Run `docker build -t vayu:1.1 .` again |
| `CreateContainerConfigError` | The Secret is missing. Do step 3 again |
| The web pod stays at `Init:0/1` | It is waiting for the database. Look at `kubectl logs db-0 -n vayu` |
| `password authentication failed` in the web log | PostgreSQL keeps the password from its first start. Use the old password, or delete the namespace and start again (this deletes the data) |
| `TLS handshake timeout` | The computer probably has no free memory. Close other programs or restart Docker Desktop |

<details name="part-6">
<summary><b>Close this section</b> ▲</summary>

Still open? Your browser is an older one. [Go to the title](#part-6) and click it.

</details>
</details>

<details id="part-7" name="part-7">
<summary><b>7. Run it without Docker</b> &nbsp;·&nbsp; GlassFish and NetBeans</summary>
<br>

You need JDK 17, Maven and GlassFish 7. NetBeans is optional.

1. Open `vayu-web` in NetBeans and run it on GlassFish 7. Or build it with `mvn package` and deploy the WAR file from `vayu-web/target`.
2. Open http://localhost:8080/vayu/
3. Sign in as `admin` / `admin`.

The React live view is at http://localhost:8080/vayu/react/index.html. React and Babel load in the browser, so there is no Node build step.

Here the app uses the default database of GlassFish. The code is the same, because it asks the server for `java:comp/DefaultDataSource`. The tables are created on the first start.

<details name="part-7">
<summary><b>Close this section</b> ▲</summary>

Still open? Your browser is an older one. [Go to the title](#part-7) and click it.

</details>
</details>

<details id="part-8" name="part-8">
<summary><b>8. Share it with a tunnel</b> &nbsp;·&nbsp; ngrok, and why not cloudflared</summary>
<br>

<p align="center"><img src="TunnelImage.png" alt="Two home networks. A direct request from the friend's router to your router is dropped. With a tunnel server in the middle, both laptops connect outward and it works." width="760"></p>

The app runs on a laptop, on port 8080. A phone on the same Wi-Fi can open it with the local address of the laptop, for example `192.168.1.25:8080`. A phone on another network cannot, because that address exists only inside the home network. The router drops the request.

A **tunnel server** solves this:

1. A small program on the laptop opens an **outgoing** connection to the tunnel server and keeps it open.
2. The tunnel server gives you a public HTTPS address.
3. A request to that address travels back through the open connection to `localhost:8080`.

No router or firewall settings change.

**Use ngrok**

1. Make a free account at [ngrok.com](https://ngrok.com). Put `ngrok.exe` in the `ngrok` folder.
2. Connect it to your account one time: `ngrok config add-authtoken <your-token>`
3. Start Vayu and **change the admin password**. With the tunnel open, anyone with the link can reach the sign-in.
4. Run `ngrok\start-ngrok.bat`.
5. Share `https://your-name.ngrok-free.dev/vayu/`. In the mobile app, use the same address without the last `/`.

With a free account, a browser first shows a warning page. Click **Visit Site**. The mobile app does not show this page.

**Why ngrok and not cloudflared**

| | ngrok, free plan | cloudflared, quick tunnel |
|---|---|---|
| Account | Free account | Not needed |
| Address | The same after every restart | A new one after every restart |
| Your own name | Paid plans only | Needs an account and your own domain |
| Warning page in the browser | Yes | No |

The address decided it. With cloudflared, every restart made a new link. Then the link had to be shared again and typed into the mobile app again. To try cloudflared, put `cloudflared.exe` in the `CloudFlared` folder and run `start-tunnel.bat`.

<details name="part-8">
<summary><b>Close this section</b> ▲</summary>

Still open? Your browser is an older one. [Go to the title](#part-8) and click it.

</details>
</details>

<details id="part-9" name="part-9">
<summary><b>9. Put it on a cloud server</b> &nbsp;·&nbsp; Azure, with a name and HTTPS</summary>
<br>

Vayu ran on a small Linux server in Azure: 2 CPUs, 4 GB of memory, Ubuntu 24.04. It was a test, and the server is deleted now, so there is no live link. These are the steps.

```mermaid
flowchart LR
    U[Phone or browser] -->|HTTPS, port 443| C
    subgraph VM[Azure Linux server, Docker Compose]
        C[Caddy<br/>certificate] -->|web:8080| W[Vayu<br/>GlassFish]
        W --> D[(PostgreSQL)]
    end
```

**1. Make the server**

```bash
az group create --name vayu-rg --location northcentralus
az vm create --resource-group vayu-rg --name vayu-vm --image Ubuntu2404 \
  --size Standard_B2als_v2 --admin-username <you> --generate-ssh-keys
```

Everything is in one resource group, so one command can delete it all later.

**2. Start Vayu on the server**

Connect with `ssh <you>@<server-ip>` and [install Docker](https://docs.docker.com/engine/install/ubuntu/). Then run:

```bash
git clone https://github.com/patelvasukumar/vayu.git
cd vayu
echo "DB_PASSWORD=$(openssl rand -hex 16)" > .env
docker compose up -d --build
```

The build took 72 seconds.

**3. Change the admin password before the app is public**

Azure blocks port 8080, so nobody else can open the app yet. An SSH tunnel lets only you in:

```bash
ssh -L 8081:localhost:8080 <you>@<server-ip>
```

Open http://localhost:8081/vayu/ on your computer, sign in and change the password.

**4. Add a name and HTTPS**

Give the IP address a DNS name and open ports 80 and 443:

```bash
az network public-ip update --resource-group vayu-rg --name vayu-vmPublicIP --dns-name <name>
az vm open-port --resource-group vayu-rg --name vayu-vm --port 80,443
```

On the server, start again with the second Compose file. It adds Caddy in front of Vayu and closes port 8080:

```bash
echo "SITE_NAME=<name>.northcentralus.cloudapp.azure.com" >> .env
docker compose -f compose.yaml -f compose.azure.yaml up -d
```

Caddy gets the HTTPS certificate and renews it by itself. The Java code does not change.

**5. Delete everything when you finish**

```bash
az group delete --name vayu-rg
```

Turning the server off is not enough, because the disk and the IP address can still cost money.

<details name="part-9">
<summary><b>Close this section</b> ▲</summary>

Still open? Your browser is an older one. [Go to the title](#part-9) and click it.

</details>
</details>

<details id="part-10" name="part-10">
<summary><b>10. Tests and GitHub Actions</b> &nbsp;·&nbsp; what runs on every push</summary>
<br>

On every push and pull request to the main branch, [GitHub Actions](https://github.com/patelvasukumar/vayu/actions/workflows/vayu.yml) runs two jobs:

| Job | What it does |
|---|---|
| **Test Vayu** | Runs the 17 unit tests on a clean computer |
| **Build and start Vayu** | Builds the Docker image, starts Vayu with its database and asks the REST API for the bouncers. No answer means a red check |

The second job starts only when the tests pass. The database password comes from GitHub Secrets.

**Does it really catch a bug?** As a test, gravity was changed from `1` to `-1`, so the balls fell up, and sent as [pull request #1](https://github.com/patelvasukumar/vayu/pull/1). After 14 seconds [the check was red](https://github.com/patelvasukumar/vayu/actions/runs/52698302085): 10 of 17 tests failed, and the change never reached the main branch.

**Run the tests yourself**

Unit tests, in `vayu-web`:

```bash
mvn test
```

Browser tests, in `vayu-web`. Vayu must be running, and Chrome must be installed:

```bash
mvn verify "-DskipITs=false" "-DbaseUrl=http://localhost:8080/vayu" "-Dheadless=true"
```

The browser tests sign in with these users. Create them in the user pages first:

| User | Password | Group |
|---|---|---|
| `admin` | `admin` | `AdmGroup` |
| `jsfuser` | `jsfpass` | `JSFGroup` |
| `apiuser` | `apipass` | `APIGroup` |
| `guestuser` | `guestpass` | `GuestGroup` |

They are only for tests on your own computer. To use other users, add for example `"-DjsfUser=..."` and `"-DjsfPassword=..."`.

<details name="part-10">
<summary><b>Close this section</b> ▲</summary>

Still open? Your browser is an older one. [Go to the title](#part-10) and click it.

</details>
</details>

<details id="part-11" name="part-11">
<summary><b>11. Mobile app</b> &nbsp;·&nbsp; Android, iOS and desktop</summary>
<br>

One JavaFX code base, built with GluonFX. Run these in `vayu-mobile`:

| Where | Command | You need |
|---|---|---|
| Desktop | `mvn javafx:run` | JDK 17 and Maven |
| Android | `mvn -Pandroid gluonfx:build gluonfx:package` | Linux and Gluon GraalVM |
| iOS | `mvn -Pios gluonfx:build gluonfx:package` | macOS, Xcode and Gluon GraalVM |

On the sign-in screen, type the server address and a user from `APIGroup` or `AdmGroup`:

| Where the app runs | Server address |
|---|---|
| Desktop, same computer | `http://localhost:8080/vayu` |
| Android emulator | `http://10.0.2.2:8080/vayu` |
| Phone on the same Wi-Fi | `http://<computer-ip>:8080/vayu` |
| Phone on any network | `https://your-name.ngrok-free.dev/vayu` |

<details name="part-11">
<summary><b>Close this section</b> ▲</summary>

Still open? Your browser is an older one. [Go to the title](#part-11) and click it.

</details>
</details>

<details id="part-12" name="part-12">
<summary><b>12. Problems and fixes</b> &nbsp;·&nbsp; what went wrong and why</summary>
<br>

| Problem | Why | Fix |
|---|---|---|
| The first start with PostgreSQL failed with more than a thousand lines of logs | The last `Caused by` had the answer: the app sent the wrong database password | The container now writes the password from `.env` into the GlassFish settings at every start |
| The timer failed when the database restarted | The database was away for a moment, and the old connections were dead | The timer now catches the error and tries again in one second. GlassFish checks each connection before it uses it |
| Two web pods would make the balls too fast | The timer runs inside every web pod | One web pod only, and the old one stops before a new one starts |
| The React view got a web page and not JSON through ngrok | ngrok shows a warning page first | The React view sends the header `ngrok-skip-browser-warning` |
| The link changed after every restart | A cloudflared quick tunnel makes a new address each time | ngrok, which keeps the same address |
| The Azure server refused the SSH key | Another group on the laptop could read the key file, so SSH ignored it | Only one account can read the file now |
| Kubernetes became too slow to answer | The laptop had only 0.8 GB of free memory | Close other programs first, and set a memory limit for each pod |

<details name="part-12">
<summary><b>Close this section</b> ▲</summary>

Still open? Your browser is an older one. [Go to the title](#part-12) and click it.

</details>
</details>

<details id="part-13" name="part-13">
<summary><b>13. Code</b> &nbsp;·&nbsp; technology and folders</summary>
<br>

| Part | Technology |
|---|---|
| Server | Jakarta EE 10 on GlassFish 7: EJB, JPA, JAX-RS, CDI, Bean Validation, Jakarta Security |
| Database | PostgreSQL 17, or the default GlassFish database without Docker |
| Web | Jakarta Faces (Facelets) and React 19 |
| Mobile | JavaFX 21 and GluonFX |
| Tests | JUnit 5 and Selenium 4 with Chrome |
| Build | Maven |
| Run | Docker Compose, Kubernetes, Caddy for HTTPS, ngrok for a public link |
| CI | GitHub Actions |

```text
vayu/
├── vayu-web/                 Jakarta EE web application
│   └── src/main/
│       ├── java/com/vayu/web/
│       │   ├── entity/           Bouncer (the movement rules) and AppUser
│       │   ├── game/             AdvanceTime, the timer
│       │   ├── business/         Database work and the first admin user
│       │   ├── rest/             The REST API
│       │   └── presentation/     Code behind the JSF pages
│       └── webapp/
│           ├── bouncer/          Bouncer pages
│           ├── appuser/          User pages
│           └── react/            React live view
├── vayu-mobile/              JavaFX mobile app
├── Dockerfile                Builds the app and puts it into GlassFish
├── docker/                   GlassFish database settings
├── compose.yaml              Vayu and PostgreSQL
├── compose.azure.yaml        Adds Caddy and HTTPS on a server
├── .env.example              Example file for the database password
├── k8s/                      Kubernetes files
├── .github/workflows/        GitHub Actions
├── ngrok/, CloudFlared/      Scripts that open a tunnel
└── docs/images/              Pictures for this page
```

<details name="part-13">
<summary><b>Close this section</b> ▲</summary>

Still open? Your browser is an older one. [Go to the title](#part-13) and click it.

</details>
</details>

<details id="part-14" name="part-14">
<summary><b>14. Links and files</b> &nbsp;·&nbsp; videos and posts</summary>
<br>

| Part | Video | LinkedIn |
|---|---|---|
| 1. ngrok: a public link for the app | [Watch](https://vasupatel.vercel.app/assets/video/vayu-demo.mp4) | [Post](https://www.linkedin.com/feed/update/urn:li:activity:7536870453915607040/) |
| 2. Docker: the whole setup in one command | [Watch](https://vasupatel.vercel.app/assets/video/vayu-docker.mp4) | [Post](https://www.linkedin.com/feed/update/urn:li:activity:7542674320288808960/) |
| 3. Azure: online when the laptop is closed | [Watch](https://vasupatel.vercel.app/assets/video/vayu-azure.mp4) | [Post](https://www.linkedin.com/feed/update/urn:li:activity:7543114133618184192/) |
| 4. GitHub Actions: a bug caught in 14 seconds | [Watch](https://vasupatel.vercel.app/assets/video/vayu-github-actions.mp4) | [Post](https://www.linkedin.com/feed/update/urn:li:activity:7544028312507990016/) |
| 5. Kubernetes: back in 23.6 seconds | [Watch](https://vasupatel.vercel.app/assets/video/vayu-kubernetes.mp4) | [Post](https://www.linkedin.com/feed/update/urn:li:activity:7544315777559019520/) |

| Link | What is inside |
|---|---|
| [Portfolio](https://vasupatel.vercel.app/#projects) | Vayu with all five videos |
| [Demo.mp4](Demo.mp4) | The full demo video as a file, 93 MB |
| [GitHub Actions runs](https://github.com/patelvasukumar/vayu/actions/workflows/vayu.yml) | Every check of this project |

<details name="part-14">
<summary><b>Close this section</b> ▲</summary>

Still open? Your browser is an older one. [Go to the title](#part-14) and click it.

</details>
</details>

## Credits

| | Work in this project |
|---|---|
| [**Vasu**](https://github.com/patelvasukumar) | Simulation and REST API, users and roles, tunnel, Docker, Azure, GitHub Actions, Kubernetes |
| **Lam** | React live view, English, Hindi and Vietnamese |
| **Kavya** | Mobile app, unit tests and browser tests |
