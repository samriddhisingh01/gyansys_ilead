# LibraNet – Java Library Management Prototype

**Author:** Samriddhi Singh  
**University:** [Your University Name]  

---

## Overview

**LibraNet** is a Java-based library management prototype demonstrating:

- Clean, **reusable design** with an abstract base class for all library items.  
- **Extensibility** via interfaces (e.g., `Playable` for audiobooks), making it easy to add new media types in the future.  
- **Strong error handling** for borrowing, returning, and duration parsing.  
- **Structured data management**, including fines with timestamps, reasons, and clean summaries.  
- Specialized behaviors for different items:
  - **Books:** Track page counts.  
  - **Audiobooks:** Play/pause functionality.  
  - **E-Magazines:** Archiving with timestamps.

This prototype showcases how **creativity, design thinking, and coding skills** can combine to build a robust, scalable, and professional foundation for a real-world library system.

---

## Features

- Borrow and return items with clear console feedback.  
- Automatic prevention of double borrowing or invalid returns.  
- Parsing of human-friendly durations (`3 days`, `10 hours`) and ISO formats (`PT48H`).  
- Fine calculation with clean output and total due reporting.  
- Modular design for future growth (Web UI, APIs, mobile apps).  
- Console output enhanced with icons (📚, 💰, 🎧, 📰) for easy readability.

---

## Dependencies

- **Java SE 8 or higher**  
- No external libraries required — uses standard Java packages:
  - `java.util.*`  
  - `java.time.*`  

---

## How to Run

1. Clone or download the project.  
2. Navigate to the project folder:

```bash
cd path/to/project

Compile the Java files:

javac LibraNetDemo.java


Run the demo:

java LibraNetDemo


Observe the console output for borrowing, returning, fines, playback, and archiving operations.
---
## Sample Output
=== 📚 LibraNet Demo Run ===

👤 User 101 borrowed item 1 for 72 hours.
👤 User 102 borrowed item 2 for 10 hours.
⚠️ Expected failure: Item 1 is already borrowed.

💰 Fines for user 101:
Fine[user=101, item=1, amount=20.00, at=2025-09-19T10:19:55, reason=Late return (demo)]
>> Total Due: ₹20.0

🎧 Playing audiobook 'Clean Code (Audio)' (600 minutes)
Is playing? true
⏸️ Paused audiobook 'Clean Code (Audio)'
Is playing? false

📰 Archived Tech Monthly (Issue #45) at 2025-09-19T10:19:55

📊 Current Library Status:
- All Audiobooks: [Audiobook[id=2, title=Clean Code (Audio), author=Robert C. Martin, available=true]]
- All Books: [Book[id=1, title=Design Patterns, author=Gamma et al., available=true]]

=== ✅ Demo Complete ===

Future Enhancements

Web UI with REST API backend for browser-based interaction.

Multi-user login and role-based access (admin/librarian/user).

Persistent storage using a database (MySQL, PostgreSQL, or SQLite).

Support for additional media types (podcasts, videos, e-books).

GUI integration (JavaFX or Swing) for desktop usage.
