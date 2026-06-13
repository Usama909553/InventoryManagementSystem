1. Project Title
Inventory Management System
2. Student Information
Student Name: Usama Mubasher
Roll Number: L1F23BSSE0431
Course: Software Construction and Development (SCD) Lab
Semester: 6th
3. Project Description
The Inventory Management System is a desktop-based Java application developed using Java Swing and MySQL. The system helps manage inventory records by allowing users to store, view, and delete information related to products, categories, and suppliers.
The application uses JDBC (Java Database Connectivity) to connect Java with a MySQL database. It provides a user-friendly graphical interface for inventory management operations.
The system includes a secure login module and a dashboard for accessing different inventory management features.
4. Features
Login System
•	User Authentication
•	Secure Login Interface
Product Management
•	Add Product
•	View Products
•	Delete Product
Category Management
•	Add Category
•	View Categories
•	Delete Category
Supplier Management
•	Add Supplier
•	View Suppliers
•	Delete Supplier
Dashboard
•	Easy Navigation Between Modules
•	Logout Functionality
Database Connectivity
•	MySQL Database Integration
•	JDBC Connectivity
5. Installation Steps
Step 1: Install Required Software
•	Java JDK 17 or later
•	IntelliJ IDEA
•	MySQL Server / XAMPP
•	MySQL Connector/J
Step 2: Create Database
Create a database named:
inventory_db
Import the provided SQL script.
Step 3: Configure Database Connection
Update the database connection settings in:
database/DatabaseConnection.java
Example:
String url = "jdbc:mysql://localhost:3306/inventory_db";
String username = "root";
String password = "";
Step 4: Add JDBC Driver
Add the MySQL Connector JAR file to the project libraries.
Step 5: Run the Application
Run:
Main.java
Default Login Credentials
Username:
admin
Password:
admin123
 7. Future Enhancements
The following features can be added in future versions:
•	Product Search Functionality
•	Product Update/Edit Feature
•	Category Update/Edit Feature
•	Supplier Update/Edit Feature
•	Inventory Reports
•	Export Data to PDF
•	Export Data to Excel
•	User Management System
•	Multiple User Roles (Admin/Staff)
•	Low Stock Alerts
•	Barcode Integration
•	Advanced Dashboard Statistics

