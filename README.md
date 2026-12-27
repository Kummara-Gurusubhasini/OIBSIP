# Number Guessing Game

## Description
This is a console-based Number Guessing Game developed in Java as part of my OIBSIP internship Task 2. The system generates a random number and the user has to guess it within a limited number of attempts. After every guess, the game gives a hint whether the guess is too high or too low.

## Features
- Random number generation for every round
- Three difficulty levels:
    - Easy: 1 to 50 with 10 attempts
    - Medium: 1 to 100 with 7 attempts
    - Hard: 1 to 200 with 5 attempts
- Too High / Too Low / Correct hints after each guess
- Attempt counter displayed during the game
- Game ends with a "You Lost!" message if attempts are finished
- Play Again option after every round
- Score summary showing result of all rounds
- Input validation for invalid level choice and out-of-range guesses

## Technologies Used
- Java
- java.util.Scanner for user input
- java.util.Random for random number generation
- ArrayList for storing round results
- Loops and if-else conditions

## How to Run
1. Open the project folder in VS Code or Command Prompt
2. Compile the program:
   javac NumberGuessingGame.java
3. Run the program:
   java NumberGuessingGame
4. Select a difficulty level and start guessing

## Sample Output
=== Welcome to Guess The Number ===

Choose Level:
1. Easy (1-50, 10 chances)
2. Medium (1-100, 7 chances)
3. Hard (1-200, 5 chances)
Enter choice: 2

Round 1 started! Guess between 1 and 100
Attempt 1/7 - Your guess: 50
Too Low!
Attempt 2/7 - Your guess: 75
Correct! You found it.

--- Score Summary ---
Round 1 - guessed in 2 attempts

## Author
Guru Subhasini
OIBSIP Java Internship - Task 2
