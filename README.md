# 📚 Library Management System - POC

![Java](https://img.shields.io/badge/Java-8+-orange?style=for-the-badge&logo=java)
![OOP](https://img.shields.io/badge/OOP-Concepts-blue?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Complete-success?style=for-the-badge)
![License](https://img.shields.io/badge/License-Educational-yellow?style=for-the-badge)
![Design Patterns](https://img.shields.io/badge/Design%20Patterns-Applied-purple?style=for-the-badge)

A proof-of-concept library management system built in Java, demonstrating core Object-Oriented Programming principles and design patterns.

## 🎯 Project Overview

This project implements a complete library system where users can manage books and magazines, including lending and returning operations with proper validation and exception handling.

## 🧩 OOP Concepts Demonstrated

- **Abstraction**: Abstract class `LibraryItem` defines common behavior
- **Encapsulation**: Private/protected attributes with controlled access
- **Inheritance**: `Book` and `Magazine` extend `LibraryItem`
- **Polymorphism**: Single collection (`List<LibraryItem>`) handles multiple types
- **Interface Implementation**: `Loanable` contract for loan operations
- **Exception Handling**: Custom exceptions with try/catch blocks
- **Collections Framework**: `ArrayList` for dynamic item management

## 📁 Project Structure

```
src/
└── libraryPOC/
    ├── LibraryItem.java               # Abstract base class
    ├── Loanable.java                  # Interface for loanable items
    ├── Book.java                      # Book implementation
    ├── Magazine.java                  # Magazine implementation
    ├── Library.java                   # Collection manager
    ├── ItemAlreadyLoanedException.java # Custom exception
    └── LibrarySystem.java             # Main class with tests
```

## 🏗️ Class Diagram

```
┌─────────────────────────┐
│   <<interface>>         │
│      Loanable           │
├─────────────────────────┤
│ + loan()                │
│ + returnItem()          │
│ + isLoaned(): boolean   │
└─────────────────────────┘
           △
           │ implements
           │
┌─────────────────────────┐
│   <<abstract>>          │
│    LibraryItem          │
├─────────────────────────┤
│ # title: String         │
│ # code: String          │
│ # loaned: boolean       │
├─────────────────────────┤
│ + LibraryItem()         │
│ + displayInfo()         │
│ # getType(): String     │
└─────────────────────────┘
           △
           │ extends
    ┌──────┴──────┐
    │             │
┌───────┐    ┌───────────┐
│  Book │    │  Magazine │
├───────┤    ├───────────┤
│-author│    │ -edition  │
└───────┘    └───────────┘

┌─────────────────────────┐
│       Library           │
├─────────────────────────┤
│ - collection: List      │
├─────────────────────────┤
│ + addItem()             │
│ + listCollection()      │
│ + listAvailable()       │
│ + findByCode()          │
└─────────────────────────┘
```

## ✨ Features

### Core Functionality
- ✅ Add books and magazines to the library collection
- ✅ Loan items with validation (prevents duplicate loans)
- ✅ Return items to mark them as available
- ✅ List complete collection
- ✅ Filter and display only available items
- ✅ Search items by code
- ✅ Custom exception handling for loan conflicts

### Item Types
- **Book**: Includes author information
- **Magazine**: Includes edition number

## 🚀 How to Run

### Prerequisites
- Java JDK 8 or higher
- Terminal/Command Prompt

### Compilation
```bash
# Navigate to project directory
cd /path/to/java-dev

# Compile all classes
javac -d out src/libraryPOC/*.java

# Run the system
java -cp out libraryPOC.LibrarySystem
```

### Alternative (if using an IDE)
1. Import the project into your IDE (IntelliJ IDEA, Eclipse, VS Code)
2. Run `LibrarySystem.java` as the main class

## 📊 Example Output

```
========================================
   LIBRARY MANAGEMENT SYSTEM - POC
========================================

--- ADDING ITEMS TO COLLECTION ---
Item 'Clean Code' added to collection
Item 'Effective Java' added to collection
Item 'JavaMagazine' added to collection
Item 'InfoWorld' added to collection

=== COMPLETE COLLECTION ===
Type: BOOK Title: Clean Code Code: L001 Status: false
Autor: Robert Martin

Type: BOOK Title: Effective Java Code: L002 Status: false
Autor: Joshua Bloch

--- TEST 1: LOANING BOOK L001 ---
✓ Book 'Clean Code' loaned successfully!

--- TEST 2: TRYING TO LOAN L001 AGAIN ---
✗ Error: The item 'Clean Code' is already loaned!

=== AVAILABLE ITEMS (Not Loaned) ===
Type: BOOK Title: Effective Java Code: L002 Status: false
Type: MAGAZINE Title: JavaMagazine Code: M001 Status: false
Type: MAGAZINE Title: InfoWorld Code: M002 Status: false
```

## 🧪 Test Coverage

The `LibrarySystem` class includes 6 comprehensive tests:

1. **Add Items**: Successfully adds books and magazines to collection
2. **List Collection**: Displays all items with details
3. **Loan Item**: Successfully loans an available item
4. **Duplicate Loan Prevention**: Throws exception when trying to loan already loaned item
5. **Return Item**: Marks item as available again
6. **Search by Code**: Finds items by code (success and failure cases)

## 🔧 Technical Details

### Exception Handling
```java
try {
    book.loan();
    System.out.println("Book loaned successfully!");
} catch (ItemAlreadyLoanedException e) {
    System.out.println("Error: " + e.getMessage());
}
```

### Polymorphic Collection
```java
List<LibraryItem> collection = new ArrayList<>();
collection.add(new Book("Title", "L001", "Author"));
collection.add(new Magazine("Title", "M001", 150));

// Polymorphism in action
for (LibraryItem item : collection) {
    item.displayInfo(); // Calls appropriate method based on actual type
}
```

### Filtering Available Items
```java
public void listAvailable() {
    for (LibraryItem item : collection) {
        if (!item.isLoaned()) {  // Filter logic
            item.displayInfo();
        }
    }
}
```

## 📚 Key Takeaways

### Design Patterns Used
- **Template Method**: `LibraryItem` defines structure, subclasses implement details
- **Strategy Pattern**: `Loanable` interface allows different loan implementations
- **Facade Pattern**: `Library` class provides simplified interface to complex operations

### SOLID Principles Applied
- **Single Responsibility**: Each class has one clear purpose
- **Open/Closed**: Easy to add new item types without modifying existing code
- **Liskov Substitution**: `Book` and `Magazine` can substitute `LibraryItem`
- **Interface Segregation**: `Loanable` interface is focused and minimal
- **Dependency Inversion**: `Library` depends on abstraction (`LibraryItem`), not concrete classes

## 🎓 Learning Outcomes

This project demonstrates practical application of:
- Abstract classes vs Interfaces
- When to use inheritance vs composition
- Exception handling best practices
- Collection framework usage
- Polymorphic behavior in Java
- Encapsulation with access modifiers
- Method overriding with `@Override`

## 🛠️ Possible Enhancements

Future improvements could include:
- [ ] Add due date tracking for loans
- [ ] Implement member/user management
- [ ] Add fine calculation for overdue items
- [ ] Persist data to file/database
- [ ] Add search by title or author
- [ ] Implement reservation system
- [ ] Add loan history tracking
- [ ] Create a simple CLI menu system
- [ ] Add unit tests with JUnit

## 👤 Author

**Thomas**
- Learning Java and Object-Oriented Programming
- Preparing for Spring Boot development

## 📄 License

This is a personal learning project created for educational purposes.

---

⭐ **Note**: This is a proof-of-concept (POC) project built as part of a Java learning journey, focusing on mastering OOP principles before advancing to frameworks like Spring Boot.
