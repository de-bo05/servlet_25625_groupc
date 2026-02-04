# Servlets2 — Login and Redirect examples

Run locally with Maven + Jetty plugin.

Prerequisites

- JDK 11+
- Maven

Run

```
mvn jetty:run
```

Open in browser (project context path is the artifactId `servlets2`):

- [index.html](src/main/webapp/index.html) — login page
- [redirect.html](src/main/webapp/redirect.html) — redirect page

Forms submit to relative paths so the servlets are reached at `/servlets2/login` and `/servlets2/redirect` when Jetty runs.
