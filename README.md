# The Little Book Haven
## CSE4006 – Object Oriented Programming Assignment

### How to Open in NetBeans
1. Open NetBeans IDE
2. File → Open Project → Select this `LittleBookHaven` folder
3. Right-click project → Run (or press F6)

### Default Login Credentials
| Role    | Username  | Password   |
|---------|-----------|------------|
| Manager | admin     | admin123   |
| Cashier | cashier1  | cash123    |

### OOP Concepts Applied
| Concept       | Where Used                                              |
|---------------|----------------------------------------------------------|
| Class         | Book, User, Cashier, Manager, BookStore, FileManager     |
| Object        | Instances of Book, Cashier, Manager throughout the app   |
| Abstraction   | `User` is abstract with abstract method `getPermissions()`|
| Inheritance   | Cashier extends User; Manager extends Cashier (multilevel)|
| Encapsulation | All model fields are private with getters/setters         |
| Polymorphism  | `getPermissions()` overridden in Cashier and Manager      |

### Features
**Cashier:**
- View all books in a styled table
- Add new books with genre categorization
- Search books by title, author, or genre filter

**Manager (all Cashier features PLUS):**
- Create new Cashier user accounts

### Data Persistence
- `data/books.csv` — stores all book records
- `data/users.csv` — stores all user accounts
- Automatically created on first run with sample data

### Project Structure
```
LittleBookHaven/
├── src/
│   └── littlebookhaven/
│       ├── Main.java                  ← Entry point
│       ├── model/
│       │   ├── User.java              ← Abstract base class
│       │   ├── Cashier.java           ← Inherits User
│       │   ├── Manager.java           ← Inherits Cashier (multilevel)
│       │   ├── Book.java              ← Book entity
│       │   └── Genre.java             ← Genre enum
│       ├── util/
│       │   ├── BookStore.java         ← Business logic / service layer
│       │   └── FileManager.java       ← File I/O (CSV read/write)
│       └── ui/
│           ├── LoginFrame.java        ← Login screen
│           └── DashboardFrame.java    ← Main application window
├── data/
│   ├── books.csv                      ← Book data (auto-created)
│   └── users.csv                      ← User data (auto-created)
├── nbproject/
│   ├── project.xml
│   └── project.properties
├── build.xml
├── manifest.mf
└── README.md
```
