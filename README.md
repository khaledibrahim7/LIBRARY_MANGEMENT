#  Library Management System  

A simple **Java SE** project for managing a library.  
The project demonstrates the use of **OOP**, **Collections**, and **Design Patterns** (Singleton + Observer).  

---

# Features
- Add / remove books.  
- Add / display users.  
- Borrow books with validation (check if book exists and is available).  
- Return books with validation (check if the user actually borrowed it).  
- Notifications sent to all observers when a book is borrowed or returned (**Observer Pattern**).  
- Only one instance of the library exists in the system (**Singleton Pattern**).  

---

# OOP Concepts Used
- **Encapsulation**: fields are private with getters/setters.  
- **Abstraction**: custom exceptions for clearer error handling.  
- **Polymorphism**: Observer interface allows multiple observer implementations.  
- **Inheritance**: exception classes extend from `Exception`.  

---

#Collections Used
- **LinkedHashMap**: to store and maintain order of books and users.  
- **ArrayList**: to keep track of observers and borrowed books.  

---

# Design Patterns
- **Singleton**: Library class is a singleton (only one instance exists).  
- **Observer**: observers get notified when a book is borrowed or returned.  
