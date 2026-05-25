# 🎯 Number Guessing Game (Java CLI)

A clean, object-oriented command-line number guessing game built in Java.  
The project demonstrates core backend engineering principles such as OOP design, input validation, state management, and modular architecture.

---

## 🚀 Features

- 🎮 Interactive CLI gameplay
- 🔢 Random number generation (1–100)
- 📊 Difficulty levels:
    - Easy (10 attempts)
    - Medium (5 attempts)
    - Hard (3 attempts)
- ✔ Input validation (ensures guesses are within range)
- ⏱ Game timer (tracks time taken per round)
- 🔁 Replay system (play multiple rounds without restarting)
- 📈 Game statistics tracking:
    - Total games played
    - Wins and losses
    - Best score (fewest attempts)

---

## 🧠 Concepts Demonstrated

This project was built to practice and demonstrate:

- Object-Oriented Programming (OOP)
- Separation of concerns (Service layer design)
- Enums for type safety (`Difficulty`)
- State management across sessions (`GameStats`)
- Loops and control flow
- Input handling with `Scanner`
- Random number generation
- Time measurement using `System.currentTimeMillis()`

---

## 🏗 Project Structure

```text
com.raphael
│
├── NumberGuessingGame.java      # Application entry point
│
├── service
│   └── GameService.java         # Core game logic
│
└── model
    ├── Difficulty.java          # Enum for difficulty levels
    └── GameStats.java           # Tracks player performance


▶ How to Run
1. Clone the repository
git clone https://github.com/Oche1-deals/number-guessing-game
2. Open in IntelliJ IDEA or any Java IDE
3. Run the main class
NumberGuessingGame.java
🎮 How the Game Works
The program starts and displays a welcome message
The user selects a difficulty level
A random number between 1 and 100 is generated
The user tries to guess the number within limited attempts
After each guess, hints are provided:
“Higher” or “Lower”
The game ends when:
The user guesses correctly 🎉
OR attempts run out ❌
Game statistics are displayed after each round
User can choose to play again
📊 Sample Output
Welcome to the Number Guessing Game!
I'm thinking of a number between 1 and 100.

Please select the difficulty level:
1. Easy (10 chances)
2. Medium (5 chances)
3. Hard (3 chances)

Enter your choice: 2
Great! You selected MEDIUM mode.
You have 5 chances.

Enter your guess: 50
Incorrect! The number is less than 50
Remaining chances: 4

Enter your guess: 25
Congratulations! You guessed the correct number in 2 attempts.
Time taken: 12 seconds.

=== GAME STATISTICS ===
Games Played: 1
Wins: 1
Losses: 0
Best Score: 2 attempts
📌 Future Improvements
Save high scores to file (persistence)
Add hint system (e.g., even/odd, range hints)
Add leaderboard system
Improve input error handling (exception handling)
Convert to Spring Boot backend service (API version)
🧑‍💻 Author

Built by Raphael
Backend Developer  | Java • Spring Boot • System Design

Link to Project : https://roadmap.sh/projects/number-guessing-game