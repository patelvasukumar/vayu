/*
 * app.jsx
 * React page that shows the live bouncers.
 * The user signs in, sees the bouncers in a table and on an animated canvas,
 * and can create, edit and delete bouncers through the RESTful API.
 */

import React, { useEffect, useRef, useState } from "react";
import { createRoot } from "react-dom/client";

const API_URL = "../resources/bouncers";
const FRAME_WIDTH = 500;
const FRAME_HEIGHT = 500;
const MAX_SPEED = 10;
const PADDING = 40;
const POLL_INTERVAL_MS = 500;
const SMOOTHING = 0.15;
const COLORS = ["#e4572e", "#29335c", "#f3a712", "#669bbc", "#a8c686", "#8e44ad", "#16a085", "#d35400"];
const NEW_BOUNCER = { x: "250", y: "0", ySpeed: "0", size: "30" };

class ApiError extends Error {
    constructor(status, message) {
        super(message);
        this.status = status;
    }
}

/**
 * Turns the user name and password into a basic authentication value.
 */
function encodeCredentials(username, password) {
    const bytes = new TextEncoder().encode(`${username}:${password}`);
    let binary = "";
    bytes.forEach((byte) => {
        binary += String.fromCharCode(byte);
    });
    return btoa(binary);
}

/**
 * Sends a request to the bouncer API and returns the answer. Throws an error if the request fails.
 */
async function callApi(credentials, path, options = {}) {
    const headers = {
        Accept: "application/json",
        Authorization: `Basic ${encodeCredentials(credentials.username, credentials.password)}`,
        // Tells ngrok to skip its "You are about to visit" warning page so the API returns JSON
        "ngrok-skip-browser-warning": "true"
    };
    if (options.body !== undefined) {
        headers["Content-Type"] = "application/json";
    }
    let response;
    try {
        response = await fetch(API_URL + path, {
            method: options.method ?? "GET",
            headers,
            body: options.body === undefined ? undefined : JSON.stringify(options.body),
            credentials: "omit",
            cache: "no-store"
        });
    } catch {
        throw new ApiError(0, "The server cannot be reached. Is GlassFish running?");
    }
    if (!response.ok) {
        throw new ApiError(response.status, describeStatus(response.status));
    }
    if (response.status === 204) {
        return null;
    }
    return response.json();
}

/**
 * Returns an easy message for an HTTP error status.
 */
function describeStatus(status) {
    switch (status) {
        case 400:
            return "The server rejected those values (400 Bad Request).";
        case 401:
            return "Wrong username or password (401 Unauthorized).";
        case 403:
            return "This account is not allowed to use the API. It must be in APIGroup or AdmGroup (403 Forbidden).";
        case 404:
            return "That bouncer no longer exists (404 Not Found).";
        default:
            return `The server answered with HTTP ${status}.`;
    }
}

/**
 * Checks the form values. Returns the bouncer if they are good, or an error message.
 */
function validate(values) {
    const rules = [
        ["x", "X", 0, FRAME_WIDTH],
        ["y", "Y", 0, FRAME_HEIGHT],
        ["ySpeed", "Y speed", -MAX_SPEED, MAX_SPEED],
        ["size", "Size", 1, Number.MAX_SAFE_INTEGER]
    ];
    const result = {};
    for (const [field, label, min, max] of rules) {
        const text = String(values[field]).trim();
        if (!/^-?\d+$/.test(text)) {
            return { error: `${label} must be a whole number.` };
        }
        const number = Number(text);
        if (number < min || number > max) {
            const range = max === Number.MAX_SAFE_INTEGER ? `at least ${min}` : `from ${min} to ${max}`;
            return { error: `${label} must be ${range}.` };
        }
        result[field] = number;
    }
    return { bouncer: result };
}

/**
 * Returns a color for the bouncer based on its id.
 */
function colorFor(id) {
    return COLORS[Math.abs(Number(id)) % COLORS.length];
}

/**
 * Sign in form for the user name and password.
 */
function LoginForm({ onLogin, error, busy }) {
    const [username, setUsername] = useState("");
    const [password, setPassword] = useState("");

    /**
     * Sends the user name and password when the form is submitted.
     */
    function handleSubmit(event) {
        event.preventDefault();
        onLogin({ username: username.trim(), password });
    }

    return (
        <form id="loginForm" className="card login" onSubmit={handleSubmit}>
            <h2>Sign in to the Bouncer API</h2>
            <p className="hint">Use an account in APIGroup or AdmGroup.</p>
            <label htmlFor="username">Username</label>
            <input id="username" value={username} onChange={(e) => setUsername(e.target.value)} autoComplete="username" required />
            <label htmlFor="password">Password</label>
            <input id="password" type="password" value={password} onChange={(e) => setPassword(e.target.value)} autoComplete="current-password" required />
            {error && <p id="loginError" className="error">{error}</p>}
            <button id="loginButton" type="submit" disabled={busy}>{busy ? "Signing in..." : "Sign in"}</button>
        </form>
    );
}

/**
 * Canvas that shows the bouncers moving.
 */
function BouncerCanvas({ bouncers }) {
    const canvasRef = useRef(null);
    const targetsRef = useRef(bouncers);
    const shownRef = useRef(new Map());

    /**
     * Keeps the newest bouncer list for the animation.
     */
    useEffect(() => {
        targetsRef.current = bouncers;
    }, [bouncers]);

    /**
     * Starts the animation and stops it when the canvas is removed.
     */
    useEffect(() => {
        let frameId;

        /**
         * Draws one frame and moves each bouncer a little toward its new position.
         */
        function drawFrame() {
            const canvas = canvasRef.current;
            const ctx = canvas.getContext("2d");
            ctx.clearRect(0, 0, canvas.width, canvas.height);

            ctx.fillStyle = "#f7f9fc";
            ctx.fillRect(PADDING, PADDING, FRAME_WIDTH, FRAME_HEIGHT);
            ctx.strokeStyle = "#c5cedb";
            ctx.lineWidth = 1;
            ctx.strokeRect(PADDING, PADDING, FRAME_WIDTH, FRAME_HEIGHT);
            ctx.strokeStyle = "#29335c";
            ctx.lineWidth = 3;
            ctx.beginPath();
            ctx.moveTo(PADDING, PADDING + FRAME_HEIGHT);
            ctx.lineTo(PADDING + FRAME_WIDTH, PADDING + FRAME_HEIGHT);
            ctx.stroke();

            const shown = shownRef.current;
            const present = new Set();
            for (const bouncer of targetsRef.current) {
                present.add(bouncer.id);
                const previous = shown.get(bouncer.id) ?? { x: bouncer.x, y: bouncer.y, size: bouncer.size };
                const next = {
                    x: previous.x + (bouncer.x - previous.x) * SMOOTHING,
                    y: previous.y + (bouncer.y - previous.y) * SMOOTHING,
                    size: previous.size + (bouncer.size - previous.size) * SMOOTHING
                };
                shown.set(bouncer.id, next);

                const radius = Math.max(next.size / 2, 2);
                ctx.fillStyle = colorFor(bouncer.id);
                ctx.beginPath();
                ctx.arc(PADDING + next.x, PADDING + next.y, radius, 0, Math.PI * 2);
                ctx.fill();
                ctx.fillStyle = "#1b1f24";
                ctx.font = "12px system-ui, sans-serif";
                ctx.textAlign = "center";
                ctx.fillText(`#${bouncer.id}`, PADDING + next.x, PADDING + next.y - radius - 4);
            }
            for (const id of [...shown.keys()]) {
                if (!present.has(id)) {
                    shown.delete(id);
                }
            }
            frameId = requestAnimationFrame(drawFrame);
        }

        frameId = requestAnimationFrame(drawFrame);
        return () => cancelAnimationFrame(frameId);
    }, []);

    return (
        <canvas
            id="bouncerCanvas"
            ref={canvasRef}
            width={FRAME_WIDTH + PADDING * 2}
            height={FRAME_HEIGHT + PADDING * 2}
        />
    );
}

/**
 * Table that shows the position, speed and size of each bouncer with edit and delete buttons.
 */
function BouncerTable({ bouncers, selectedId, onEdit, onDelete }) {
    if (bouncers.length === 0) {
        return <p id="emptyMessage" className="hint">No bouncers yet. Create one below.</p>;
    }
    return (
        <table id="bouncerTable">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>X</th>
                    <th>Y</th>
                    <th>Y speed</th>
                    <th>Size</th>
                    <th></th>
                </tr>
            </thead>
            <tbody>
                {bouncers.map((bouncer) => (
                    <tr key={bouncer.id} className={bouncer.id === selectedId ? "selected" : undefined}>
                        <td>
                            <span className="swatch" style={{ background: colorFor(bouncer.id) }}></span>
                            {bouncer.id}
                        </td>
                        <td>{bouncer.x}</td>
                        <td>{bouncer.y}</td>
                        <td>{bouncer.ySpeed}</td>
                        <td>{bouncer.size}</td>
                        <td className="actions">
                            <button type="button" className="edit" onClick={() => onEdit(bouncer)}>Edit</button>
                            <button type="button" className="delete danger" onClick={() => onDelete(bouncer)}>Delete</button>
                        </td>
                    </tr>
                ))}
            </tbody>
        </table>
    );
}

/**
 * Form used to create or edit a bouncer.
 */
function BouncerForm({ id, title, values, onChange, onSubmit, onCancel, submitLabel, busy }) {
    /**
     * Saves the new value when a field changes.
     */
    function handleField(event) {
        onChange({ ...values, [event.target.name]: event.target.value });
    }

    /**
     * Saves the bouncer when the form is submitted.
     */
    function handleSubmit(event) {
        event.preventDefault();
        onSubmit();
    }

    return (
        <form id={id} className="card bouncer-form" onSubmit={handleSubmit}>
            <h3>{title}</h3>
            <div className="fields">
                <label>X <input name="x" inputMode="numeric" value={values.x} onChange={handleField} /></label>
                <label>Y <input name="y" inputMode="numeric" value={values.y} onChange={handleField} /></label>
                <label>Y speed <input name="ySpeed" inputMode="numeric" value={values.ySpeed} onChange={handleField} /></label>
                <label>Size <input name="size" inputMode="numeric" value={values.size} onChange={handleField} /></label>
            </div>
            <div className="buttons">
                <button type="submit" className="save" disabled={busy}>{submitLabel}</button>
                {onCancel && <button type="button" className="cancel secondary" onClick={onCancel}>Cancel</button>}
            </div>
        </form>
    );
}

/**
 * Main part of the page. It handles sign in, updates and changes to bouncers.
 */
function App() {
    const [credentials, setCredentials] = useState(null);
    const [bouncers, setBouncers] = useState([]);
    const [lastUpdated, setLastUpdated] = useState(null);
    const [loginError, setLoginError] = useState("");
    const [signingIn, setSigningIn] = useState(false);
    const [connectionError, setConnectionError] = useState("");
    const [message, setMessage] = useState(null);
    const [draft, setDraft] = useState(null);
    const [newBouncer, setNewBouncer] = useState(NEW_BOUNCER);
    const [saving, setSaving] = useState(false);

    /**
     * Returns the bouncers sorted by id.
     */
    function sortById(list) {
        return [...list].sort((a, b) => a.id - b.id);
    }

    /**
     * Signs the user out and clears the page.
     */
    function signOut(reason) {
        setCredentials(null);
        setBouncers([]);
        setDraft(null);
        setMessage(null);
        setConnectionError("");
        setLoginError(reason ?? "");
    }

    /**
     * Tries to sign in by getting the bouncer list.
     */
    async function handleLogin(attempt) {
        setSigningIn(true);
        setLoginError("");
        try {
            const data = await callApi(attempt, "");
            setBouncers(sortById(data));
            setLastUpdated(new Date());
            setCredentials(attempt);
        } catch (error) {
            setLoginError(error.message);
        } finally {
            setSigningIn(false);
        }
    }

    /**
     * Gets the bouncer list again and again while the user is signed in.
     */
    useEffect(() => {
        if (!credentials) {
            return undefined;
        }
        let stopped = false;
        let timerId;

        /**
         * Gets the bouncers once. Signs the user out if access is denied.
         */
        async function poll() {
            try {
                const data = await callApi(credentials, "");
                if (!stopped) {
                    setBouncers(sortById(data));
                    setLastUpdated(new Date());
                    setConnectionError("");
                }
            } catch (error) {
                if (stopped) {
                    return;
                }
                if (error.status === 401 || error.status === 403) {
                    stopped = true;
                    signOut(error.message);
                    return;
                }
                setConnectionError(error.message);
            } finally {
                if (!stopped) {
                    timerId = setTimeout(poll, POLL_INTERVAL_MS);
                }
            }
        }

        timerId = setTimeout(poll, POLL_INTERVAL_MS);
        return () => {
            stopped = true;
            clearTimeout(timerId);
        };
    }, [credentials]);

    /**
     * Runs a change and shows a message when it works or fails.
     */
    async function runChange(action, successText) {
        setSaving(true);
        setMessage(null);
        try {
            await action();
            setMessage({ type: "success", text: successText });
            return true;
        } catch (error) {
            if (error.status === 401 || error.status === 403) {
                signOut(error.message);
            } else {
                setMessage({ type: "error", text: error.message });
            }
            return false;
        } finally {
            setSaving(false);
        }
    }

    /**
     * Creates a new bouncer with the values from the form.
     */
    async function handleCreate() {
        const { bouncer, error } = validate(newBouncer);
        if (error) {
            setMessage({ type: "error", text: error });
            return;
        }
        const created = await runChange(async () => {
            const saved = await callApi(credentials, "", { method: "POST", body: bouncer });
            setBouncers((current) => sortById([...current.filter((b) => b.id !== saved.id), saved]));
        }, "Bouncer created.");
        if (created) {
            setNewBouncer(NEW_BOUNCER);
        }
    }

    /**
     * Opens the edit form with the values of the chosen bouncer.
     */
    function handleEdit(bouncer) {
        setMessage(null);
        setDraft({
            id: bouncer.id,
            x: String(bouncer.x),
            y: String(bouncer.y),
            ySpeed: String(bouncer.ySpeed),
            size: String(bouncer.size)
        });
    }

    /**
     * Saves the changes made in the edit form.
     */
    async function handleSaveDraft() {
        const { bouncer, error } = validate(draft);
        if (error) {
            setMessage({ type: "error", text: error });
            return;
        }
        const id = draft.id;
        const saved = await runChange(async () => {
            const updated = await callApi(credentials, `/${id}`, { method: "PUT", body: { id, ...bouncer } });
            setBouncers((current) => current.map((b) => (b.id === id ? updated : b)));
        }, `Bouncer ${id} saved.`);
        if (saved) {
            setDraft(null);
        }
    }

    /**
     * Deletes the chosen bouncer after the user confirms.
     */
    async function handleDelete(bouncer) {
        if (!window.confirm(`Delete bouncer ${bouncer.id}?`)) {
            return;
        }
        const deleted = await runChange(async () => {
            await callApi(credentials, `/${bouncer.id}`, { method: "DELETE" });
            setBouncers((current) => current.filter((b) => b.id !== bouncer.id));
        }, `Bouncer ${bouncer.id} deleted.`);
        if (deleted && draft && draft.id === bouncer.id) {
            setDraft(null);
        }
    }

    return (
        <main>
            <header>
                <h1>Bouncer Live View</h1>
                <a href="../index.xhtml">Home</a>
            </header>

            {!credentials && <LoginForm onLogin={handleLogin} error={loginError} busy={signingIn} />}

            {credentials && (
                <>
                    <div className="status">
                        <span id="signedInAs">Signed in as <strong>{credentials.username}</strong></span>
                        <span id="bouncerCount">{bouncers.length} bouncer{bouncers.length === 1 ? "" : "s"}</span>
                        {lastUpdated && <span id="lastUpdated">Updated {lastUpdated.toLocaleTimeString()}</span>}
                        <button id="logoutButton" type="button" className="secondary" onClick={() => signOut("")}>Sign out</button>
                    </div>
                    {connectionError && <p id="connectionError" className="error">{connectionError}</p>}
                    {message && <p id="message" className={message.type}>{message.text}</p>}

                    <div className="layout">
                        <section className="canvas-panel">
                            <BouncerCanvas bouncers={bouncers} />
                        </section>
                        <section className="data-panel">
                            <BouncerTable
                                bouncers={bouncers}
                                selectedId={draft ? draft.id : null}
                                onEdit={handleEdit}
                                onDelete={handleDelete}
                            />
                            {draft && (
                                <BouncerForm
                                    id="editForm"
                                    title={`Edit bouncer ${draft.id}`}
                                    values={draft}
                                    onChange={setDraft}
                                    onSubmit={handleSaveDraft}
                                    onCancel={() => setDraft(null)}
                                    submitLabel="Save"
                                    busy={saving}
                                />
                            )}
                            <BouncerForm
                                id="createForm"
                                title="Create a bouncer"
                                values={newBouncer}
                                onChange={setNewBouncer}
                                onSubmit={handleCreate}
                                submitLabel="Create"
                                busy={saving}
                            />
                        </section>
                    </div>
                </>
            )}
        </main>
    );
}

createRoot(document.getElementById("root")).render(<App />);
