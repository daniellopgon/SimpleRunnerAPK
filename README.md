# 📱 Simple Runner APK

A simple side-scrolling **runner game** built in **Kotlin** for Android.

---

## 🎯 Project Goal

Create a 2-D side-scroller where the player (a burglar) runs automatically, must **jump over obstacles** and **collect money** to score points.  
After each run the player can save his / her name and score to a local leaderboard.

---

## 🕹️ Game Mechanics

| Feature        | Description                                                |
| -------------- | ---------------------------------------------------------- |
| **Jump**       | Tap anywhere on screen to jump; release to fall.           |
| **Obstacles**  | Spawn randomly from the right; collision → game over.      |
| **Money**      | Spawn randomly; each coin collected adds 1 point.          |
| **Scoreboard** | Persist scores locally with SQLite; view / replay anytime. |

---

## 🧰 Technologies

| Tech            | Purpose                                                |
| --------------- | ------------------------------------------------------ |
| **Kotlin**      | Main language (JVM/Android).                           |
| **Android Studio**| IDE & build system.                                  |
| **SQLite**      | Lightweight DB for leaderboard.                        |
| **Glide**       | Load GIFs / images smoothly.                           |
| **Coroutines**  | Keep UI responsive while game loop runs on a thread.   |



---

## 🏗️ Project Structure

├── MainActivity.kt           # Launcher UI (Start / Scoreboard buttons)
├── Scoreboard.kt             # Read & display DB scores
├── Game.kt                   # Game Activity (renders UI, handles input)
├── GameLogic.kt              # Background thread – game loop, physics, spawning
├── DBHelper.kt               # SQLite helper – table scoreboard(id, name, score)
└── res/
├── drawable/             # PNGs: bg, burglar, obstacle, money
├── anim/bg_scroll.xml    # Background endless scroll animation
└── layout/               # XML layouts for Main, Scoreboard, Game

