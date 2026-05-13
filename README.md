# Vector – Task Management System (Backend Project)

## Overview

Vector is a Java-based task management system designed to simulate backend architecture principles such as layered design, persistence, filtering, and sorting logic.

It allows users to create, edit, delete, and organize tasks through a console-based interface while maintaining a clean separation between UI, service logic, analysis logic, and data persistence.

---

## Features

- Create, edit, and delete tasks
- Store tasks with persistent CSV file storage
- Sort tasks by:
  - Deadline
  - Priority score
- Filter tasks by:
  - Deadline (date, days before deadline, or none)
  - Difficulty
  - Status
- Task status tracking
- Console-based interactive UI
- Clean layered architecture:
  - UI Layer (Console interaction)
  - Service Layer (Task operations)
  - Analysis Layer (Sorting & filtering logic)
  - Repository Layer (File persistence)

---

## Architecture

Vector follows a layered backend-style architecture:
UI (Console)
     ↓
TaskService/
TaskAnalysis
     ↓
TaskRepository
     ↓
CSV File Storage


Each layer has a clear responsibility to ensure modularity and maintainability.

---

## Getting Started

### Requirements
- Java 17 or higher
- Any Java IDE (Eclipse recommended)

### Setup
1. Clone or download the repository
2. Import the project as a Maven project in your IDE
3. Run the main application class
4. Use the console menu to interact with the system

---

## Project Goals

This project was built to practice and demonstrate:
- Backend architecture design principles
- Separation of concerns
- Data persistence without databases (CSV-based storage)
- Input validation and error handling
- Sorting and filtering algorithms
- State-based console UI design

---

## Future Improvements

Planned upgrades include:
- REST API implementation using Spring Boot
- Database integration (SQL)
- Web or mobile frontend
- Priority scoring system refinement
- User authentication system

---

## Author

Maintained by me, a solo developer building backend fundamentals and transitioning toward API development and system design.
