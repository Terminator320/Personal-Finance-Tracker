# Personal Finance Tracker

A Java-based personal finance management application with both a graphical interface (JavaFX) and a command-line interface. It allows users to track their income, expenses, and transactions efficiently, supporting features like file saving, input validation, and transaction history.

---

## 📚 Table of Contents

- [Features](#features)
- [Installation](#installation)
- [Usage](#usage)
- [Configuration](#configuration)
- [Dependencies](#dependencies)
- [Project Structure](#project-structure)
- [Examples](#examples)
- [Troubleshooting](#troubleshooting)
- [Contributors](#contributors)
- [License](#license)

---

## 🚀 Features

- Add, view, and manage income and expenses
- View and search transaction history
- Dual interface: GUI (JavaFX) and Console (CLI)
- Persistent file saving and loading
- Input validation with helpful prompts
- Custom exception handling

---

## 🛠 Installation

### Requirements

- Java Development Kit (JDK) 11 or later
- JavaFX SDK (if using GUI)
- A Java IDE (IntelliJ IDEA, Eclipse, VS Code) or terminal

### Setup Instructions

1. Clone or download the repository:
   ```bash
   git clone https://github.com/yourusername/finance-tracker.git
   cd finance-tracker
   ```

2. If using an IDE:
   - Import the project as a Java application.
   - Add JavaFX libraries to your build path (for GUI mode).

3. If using the terminal:
   - Compile all `.java` files:
     ```bash
     javac *.java
     ```
   - Run the console version:
     ```bash
     java ConsoleMenu
     ```

---

## 🖥️ Usage

### Option 1: GUI Mode

- Run the application using:
  ```bash
  java PersonalFinanceTracker
  ```
- Requires JavaFX.
- Use the UI to:
  - Add income/expense entries
  - View and search transaction history
  - Save and load data

### Option 2: Console Mode

- Run using:
  ```bash
  java ConsoleMenu
  ```
- Text-based menu allows:
  - Adding income or expenses
  - Viewing all transactions
  - Exiting and saving data

---

## ⚙️ Configuration

- **FXML File**: `MainGUI.fxml` defines the GUI layout.
- **User Input**: Validated through `UserInputManager`.
- **Data Persistence**: Handled via `FileHandler.java`.
- You can customize categories and file paths within the source files if needed.

---

## 📦 Dependencies

- JavaFX (for GUI interface)
- Java SE libraries: `java.util`, `java.io`, `java.time`, etc.

---

## 📁 Project Structure

```
.
├── ConsoleMenu.java                # CLI interface for managing finances
├── Expense.java                    # Model class for expense entries
├── FileHandler.java                # Manages file read/write for transactions
├── FinanceManager.java            # Core logic for managing finances
├── Income.java                    # Model class for income entries
├── MainController.java            # JavaFX controller for UI interaction
├── MainGUI.fxml                   # UI layout (FXML)
├── MainGUI.java                   # JavaFX application entry point
├── PersonalFinanceTracker.java    # Application launcher
├── Transaction.java               # Data model for transactions
├── TransactionNotFoundException.java # Custom exception for missing transactions
├── UserInputManager.java          # Handles and validates user input
```

---

## 🧪 Examples

### Example: Adding an Income Entry (GUI)

1. Click "Add Income"
2. Fill out source, amount, and date
3. Click "Submit" to save it

### Example: Adding an Expense (Console)

1. Run `ConsoleMenu`
2. Select "Add Expense"
3. Enter expense name, amount, and date

---

## 🛠 Troubleshooting

- **JavaFX errors**: Ensure JavaFX SDK is configured in your IDE or passed using VM arguments.
- **FXML not loading**: Make sure `MainGUI.fxml` is in the correct path.
- **File errors**: Verify read/write permissions in your OS.

---

## 👥 Contributors

- George Vogas – Developer & Designer  

---

## 📄 License

This project is licensed under the [MIT License](LICENSE).
