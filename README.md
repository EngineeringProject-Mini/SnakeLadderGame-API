# SnakeLadderGame API

This is a simple ATM backend application built using Spring Boot.

It provides basic REST APIs for ATM operations like deposit, withdrawal, and balance check.

---

## 🚀 Getting Started

### 1. Generate Project with Spring Initializr

1. Go to [Spring Initializr](https://start.spring.io/).
2. Fill in the details:
    - Project: Maven
    - Language: Java
    - Spring Boot Version: (latest stable, e.g., 3.x.x)
    - Group: snakeandladdergame
    - Artifact:
    - Name: snakeandladdergame
    - Packaging: Jar
    - Java: 17 (or your installed version)
3. Add dependencies:
    - Spring Web
    - 
        - Lombok
4. Click Generate, and extract the downloaded project.

---

### 2. Open in IntelliJ IDEA

1. Open IntelliJ IDEA.
2. Import the project by selecting the extracted folder.
3. Wait until Maven builds the project and dependencies are downloaded.

---

### 3. Run the Application

1. Locate the main class:
src/main/java/snakeandladdergame.java
2. Right-click and select Run 'Application'.
3. The application will start on [http://localhost:8080](http://localhost:8080/) by default.

---


## 🛠️ Tech Stack

- Java 17+
- Spring Boot
- Maven
- REST API


---

# 🎲 Snake and Ladder API – Endpoints

This controller allows you to **create, start, and track** a Snake & Ladder game.

---

## ✅ API Endpoints

### 1. Create Game

**Request**

```
POST /api/snake-ladder/create?boardSize=100&players=Alice&players=Bob
```

**Description** → Creates a new Snake & Ladder game with:

* `boardSize` → size of the board (e.g., 100)
* `players` → list of players

(Default snakes & ladders are automatically added).
<img width="1366" height="768" alt="Screenshot (406)" src="https://github.com/user-attachments/assets/b65bf537-b235-427c-a890-b745e0389975" />

---

### 2. Start Game

**Request**

```
POST /api/snake-ladder/start
```

**Description** → Starts the game play.

* Runs the game in the background.
* Players will roll dice turn by turn until someone wins.
<img width="1366" height="768" alt="Screenshot (407)" src="https://github.com/user-attachments/assets/b648f5e8-1a52-4992-8c89-917d54a7bc67" />

---

### 3. Get Game Status (Printed in Console)

**Request**

```
GET /api/snake-ladder/status
```

**Description** → Fetches the **current game status**.

* Returns `"No game created yet."` if no game exists.
* Otherwise shows the **ongoing game state** (`status`).
<img width="1366" height="768" alt="Screenshot (408)" src="https://github.com/user-attachments/assets/b36a86ac-fe89-4933-ad0e-818fd28dc15f" />

---

