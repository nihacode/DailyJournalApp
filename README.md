# DailyJournalApp

A Java-based desktop application to write and store daily journals digitally. Built using **Swing GUI**, **OOP concepts**, **file handling**, and **packages**.

---

## Basic Structure of the App

```
DailyJournalApp/
├─ src/
│   └─ main/
│       ├─ gui/          # Swing GUI classes
│       │   └─ JournalApp.java
│       ├─ model/        # Data / OOP classes
│       │   └─ JournalEntry.java
│       ├─ util/         # File handling utilities
│       │   └─ FileManager.java
│       └─ Main.java     # Entry point
├─ journals/             # Folder to store saved journal files
└─ README.md
```

---

## 🛠 Technologies & Concepts Used

1. Java JDK 17
2. Swing GUI for user interface
3. OOP concepts: classes, objects, packages, encapsulation
4. Event Handling: `ActionListener` for button clicks
5. File Handling: save and read journals from a text file
6. Exception Handling: handling I/O errors gracefully
7. Packages: `main.gui`, `main.model`, `main.util`
8. Optional: Can be extended with JDBC for database storage

---

## ⚡ Features

1. Add daily journal entries with **title and content**
2. Automatically store entries in a text file (`journals/journal.txt`)
3. View all saved journal entries in a **scrollable window**
4. User-friendly GUI interface

---

## 📦 Installation & Setup

1. Clone the repository:

```bash
git clone https://github.com/YOUR-USERNAME/DailyJournalApp.git
```

2. Navigate to the project folder:

```bash
cd DailyJournalApp/src
```

3. Compile the program:

```bash
javac main/Main.java
```

4. Run the program:

```bash
java main.Main
```

> Make sure you have **Java JDK 17** installed.

---

## 📌 How to Use

1. Open the application.
2. Enter a **Title** for your journal entry.
3. Write your **Content** in the text area.
4. Click **Save Entry** to store it.
5. Click **View All** to see all saved entries.

---

## 🤝 Contribution

1. Fork the repository.
2. Create a new branch:

```bash
git checkout -b feature/your-feature-name
```

3. Make your changes.
4. Commit your changes:

```bash
git commit -m "Add some feature"
```

5. Push to the branch:

```bash
git push origin feature/your-feature-name
```

6. Open a **Pull Request** on GitHub.

---

## 📄 License

This project is **open source**. You can use and modify it for learning and personal purposes.

---

