AIR RESERVATION SYSTEM (JAVA)

OVERVIEW

This project is a simple console-based Air Reservation System developed using Java. The application simulates a basic airline ticket booking process. It is intended for learning purposes and helps understand how real-world systems can be modeled using object-oriented programming concepts.

The program allows a user to log in, view available flights, book tickets, calculate GST (tax), complete payment, and exit the system. The entire application runs in the terminal and does not use any database or external frameworks.

---

PROJECT PURPOSE

The main purpose of this project is:

* To demonstrate Java Object-Oriented Programming concepts
* To practice console-based application development
* To understand class interaction and program flow
* To simulate a real-world airline booking scenario

---

TECHNOLOGIES USED

Programming Language: Java
Java Version: Java 8 or above
Execution Type: Console / Terminal based
Libraries Used:

* java.util
* java.time

---

CLASSES USED IN THE PROJECT

1. User Class

Purpose:
The User class is responsible for handling user-related information such as username and password. It validates login credentials before allowing access to the system.

Concepts Used:

* Class and object
* Variables
* Methods
* Encapsulation

---

2. Flight Class

Purpose:
The Flight class represents flight details such as flight number, source, destination, travel date, ticket price, and available seats.

Concepts Used:

* Class and object
* ArrayList to store multiple flights
* LocalDate for travel date
* Data abstraction

---

3. Ticket Class

Purpose:
The Ticket class stores booking details like passenger name, selected flight, ticket amount, GST amount, total fare, and payment status.

Concepts Used:

* Inheritance
* Boolean variables
* GST calculation logic
* Method reuse

---

4. AIrReservationSimple Class (Main Class)

Purpose:
This is the main class that controls the complete flow of the program. It displays menus, takes user input, calls other classes, and manages the booking process.

Concepts Used:

* Main method
* Scanner for input
* Loops
* Conditional statements
* Program control flow

---

OBJECT-ORIENTED PROGRAMMING CONCEPTS EXPLAINED

1. Classes and Objects

Each real-world entity such as User, Flight, and Ticket is represented using a class. Objects are created from these classes to access their properties and methods.

Example:
User u = new User();
Flight f = new Flight();
Ticket t = new Ticket();

---

2. Encapsulation

Encapsulation means binding data and methods together in a class. Variables are accessed through class methods, which improves code organization and security.

---

3. Inheritance

The Ticket class extends another class, allowing it to reuse existing properties and methods. This avoids code duplication and improves maintainability.

---

4. Polymorphism (Basic Concept)

Although method overriding is not heavily used, the design follows polymorphic behavior where objects interact through method calls depending on their role.

---

JAVA CONCEPTS USED

1. Scanner Class

The Scanner class is used to take user input from the keyboard.

Example:
Scanner sc = new Scanner(System.in);

---

2. ArrayList

ArrayList is used to store multiple flight objects dynamically.

Example:
ArrayList<Flight> flights = new ArrayList<>();

---

3. LocalDate

LocalDate is used to represent flight travel dates. It is safer and more efficient than older Date classes.

---

4. Conditional Statements

If-else and switch statements are used for:

* Login validation
* Menu selection
* Seat availability check
* Payment confirmation

---

5. Loops

Loops are used to display menus repeatedly until the user exits the system.

---

GST CALCULATION EXPLAINED

GST (Goods and Services Tax) is calculated as a percentage of the ticket price.

Logic:
GST Amount = Ticket Price × GST Rate
Total Amount = Ticket Price + GST Amount

This simulates real airline fare calculation.

---

PAYMENT HANDLING

A boolean variable is used to track payment status.

If payment is successful:

* Ticket is confirmed
* Seat count is reduced

If payment is not done:

* Booking is not confirmed

---

CONSOLE OUTPUT FORMATTING

ANSI escape codes are used to display colored messages in the console for better user experience.

Examples:

* Green text for success messages
* Red text for errors
* Purple text for exit message

---

PROGRAM FLOW STEP BY STEP

1. Program starts
2. User logs in
3. Main menu is displayed
4. User selects an option
5. Flights are displayed or booking is done
6. GST and total amount are calculated
7. Payment is processed
8. Ticket confirmation is shown
9. User exits the program

---

HOW TO RUN THE PROGRAM

Step 1: Compile the Java file
javac AIrReservationSimple.java

Step 2: Run the program
java air.AIrReservationSimple

---

LEARNING OUTCOMES

By completing this project, you will learn:

* Java fundamentals
* Object-oriented programming
* Menu-driven applications
* Real-world logic simulation
* Clean code structure

---

FUTURE IMPROVEMENTS

* Database integration
* GUI using JavaFX or Swing
* Online payment gateway
* Seat selection system
* Multiple user support

---

PROJECT USAGE

This project is suitable for:

* Engineering mini-projects
* Java practice
* Academic submissions
* Beginner-level learning

---

LICENSE

This project is created for educational purposes only.

END OF DOCUMENT
