# BIT235-WS

Spring Boot MVC application for a simple wiki administrator login flow.

This repository contains a small Spring Boot app with login, welcome, forum, form, and result pages.

## Prerequisites

- Windows PowerShell or Command Prompt
- JDK 17 or higher
- No separate Gradle install needed, because the project uses the Gradle Wrapper

## Login credentials

- **Username:** `iker`
- **Password:** `123`

## How to run

Open a terminal in the project root and run:

```powershell
.\gradlew.bat bootRun
```

Then open this address in your browser:

```text
http://localhost:8080/login
```

## How to test

Run the tests from the project root:

```powershell
.\gradlew.bat test
```

## Key files

- `src/main/java/com/bit235/springtime/SpringBootClassApplication.java`
- `src/main/java/com/bit235/springtime/controller/LoginController.java`
- `src/main/java/com/bit235/springtime/controller/ForumController.java`
- `src/main/java/com/bit235/springtime/controller/FormController.java`
- `src/main/java/com/bit235/springtime/service/AuthService.java`
- `src/main/resources/templates/login.html`
- `src/main/resources/templates/welcome.html`
- `src/main/resources/templates/error.html`
- `src/main/resources/templates/forum.html`
- `src/main/resources/templates/form.html`
- `src/main/resources/templates/result.html`
- `src/main/resources/static/css/style.css`

## What success looks like

- `GET /login` shows the login form
- Correct credentials show the welcome page
- Incorrect credentials show the error page

## GitHub repository

This project is intended to be published publicly as `gonzaleziker/BIT235-WS`.

