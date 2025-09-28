# DailyJournalApp
A Java-based desktop application to write and store daily journals digitally. Built using Swing GUI, OOP concepts, file handling, and packages.



BASIC STRUCTURE OF THE APP:
___________________________________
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



🛠 Technologies & Concepts Used
___________________________________
1 Java JDK 17
2 Swing GUI for user interface
3 OOP concepts: classes, objects, packages, encapsulation
4 Event Handling: ActionListener for button clicks
5 File Handling: save and read journals from a text file
6 Exception Handling: handling I/O errors gracefully
7 Packages: main.gui, main.model, main.util
8 Optional: Can be extended with JDBC for database storage.


⚡ Features
___________________________________
1 Add daily journal entries with title and content
2 Automatically store entries in a text file (journals/journal.txt)
3 View all saved journal entries in a scrollable window
4 User-friendly GUI interface


📦 Installation & Setup
___________________________________
Clone the repository
git clone https://github.com/YOUR-USERNAME/DailyJournalApp.git

Navigate to the project folder
cd DailyJournalApp/src

Compile the program
javac main/Main.java

Run the program
java main.Main


📌 How to Use
___________________________________
1 Open the application.
2 Enter a Title for your journal entry.
3 Write your Content in the text area.
4 Click Save Entry to store it.
5 Click View All to see all saved entries.


🤝 Contribution
___________________________________
Fork the repository.

Create a new branch:
git checkout -b feature/your-feature-name

Make your changes.

Commit your changes:
git commit -m "Add some feature"

Push to the branch:
git push origin feature/your-feature-name

Open a Pull Request on GitHub.


📄 License
___________________________________
This project is open source. You can use and modify it for learning and personal purposes.