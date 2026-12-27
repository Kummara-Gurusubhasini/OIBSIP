# ATM Interface

## Description
This is a console-based ATM Interface simulation developed in Java as part of my OIBSIP internship Task 3. The user can login with a User ID and PIN and perform basic banking operations like withdraw, deposit, transfer, and view transaction history.

## Features
- Login with User ID and PIN
- Access denied after 3 incorrect attempts
- Transaction History, Withdraw, Deposit, Transfer, Quit options
- Insufficient Funds validation
- All transactions stored using ArrayList

## Classes Used
- Main.java - Entry point
- ATM.java - Login and menu operations
- Account.java - User details and balance
- Bank.java - Stores all accounts using HashMap
- Transaction.java - Single transaction record

## Technologies Used
- Java, OOP, Encapsulation
- Scanner, ArrayList, HashMap
- Switch-case for menu

## How to Run
javac Main.java
java Main

## Test Login
- User ID: suha01, PIN: 1234, Balance: Rs.5000
- User ID: rahul02, PIN: 5678, Balance: Rs.3000

## Author
Guru Subhasini
OIBSIP Java Internship - Task 3