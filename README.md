# AI Model Subscription Management System

## Introduction

Welcome to my **AI Model Subscription Management System** repository!

This project is a Java-based application developed as part of my programming coursework. The main purpose of this project is to manage different subscription plans for AI models, including Personal Plans and Pro Plans.

The application allows users to create and manage subscription plans, enter prompts, calculate token usage, purchase additional prompts, and manage team members. It also provides a graphical user interface (GUI) built using Java Swing, making it easier for users to interact with the system.

This project demonstrates the practical implementation of Object-Oriented Programming (OOP) concepts in Java, including abstraction, inheritance, encapsulation, polymorphism, method overriding, and ArrayList collections.

The system also includes input validation, exception handling, and file operations to make subscription management more organized and user-friendly.

## About the Project

**Project Name:** AI Model Subscription Management System  
**Student Name:** Kritika Rouniyar  
**Module:** Programming  
**Programming Language:** Java  
**GUI Framework:** Java Swing  
**IDE:** BlueJ  
**Repository:** AIModel

## Project Objectives

The main objectives of this project are:

- Develop a Java application for managing AI model subscription plans.
- Implement Object-Oriented Programming concepts.
- Understand the use of abstract classes and inheritance.
- Apply encapsulation to protect and manage data.
- Implement polymorphism through method overriding.
- Use ArrayList to store multiple subscription plans.
- Calculate token usage based on prompt text and response length.
- Manage Personal and Pro subscription plans.
- Validate user input and handle possible errors.
- Develop a graphical user interface using Java Swing.
- Implement file operations to export and load plan information.

## Main Features

The AI Model Subscription Management System includes the following features:

### 1. Personal Plan Management

Users can create and manage Personal Plans.

Features include:
- Add a new Personal Plan.
- Set the AI model name and subscription price.
- Define the model parameter count and context window.
- Set the available number of prompts.
- Purchase additional prompts.
- Check remaining prompts.
- Enter prompts and calculate token usage.

### 2. Pro Plan Management

The Pro Plan is designed for team collaboration.

Features include:
- Add a new Pro Plan.
- Set model details and subscription price.
- Define available team slots.
- Add team members.
- Remove existing team members.
- Check remaining team slots.
- Enter prompts without a prompt limit.
- Validate token usage against the context window.

### 3. Prompt and Token Calculation

The system calculates token usage based on the prompt text and requested response length.

The calculation used in the application is:

```java
int promptTokens = (int) Math.ceil(promptText.length() / 4.0);
return promptTokens + responseLength;
```

The total token count is checked against the model's context window before executing the prompt.

### 4. Graphical User Interface (GUI)

The application uses Java Swing to provide a graphical interface.

Users can interact with different buttons and input fields to:

- Add Personal Plans.
- Add Pro Plans.
- Display all subscription plans.
- Enter prompts.
- Add and remove team members.
- Check subscription plan types.
- Purchase additional prompts.
- Clear input fields.
- Export plan information to a file.
- Load and view information from a file.

### 5. Input Validation and Exception Handling

The application includes validation to prevent common input errors.

Examples include:
- Preventing empty model names.
- Preventing numeric-only model names.
- Checking valid numeric inputs.
- Checking subscription plan indexes.
- Preventing invalid prompt purchases.
- Checking whether a plan supports team members.
- Handling invalid integer and decimal inputs.

### 6. File Handling

The application provides two file-related features:

- **Export to File:** Saves subscription plan information into a selected text file.
- **Load From File:** Reads the selected text file and displays its contents in a separate window.

## Object-Oriented Programming Concepts Used

This project demonstrates several important Object-Oriented Programming concepts.

### 1. Abstraction

The `AIModel` class is an abstract parent class that defines common properties and methods for different AI subscription plans.

It contains abstract methods such as:

- `display()`
- `enterPrompt()`

### 2. Inheritance

The `PersonalPlan` and `ProPlan` classes inherit from the `AIModel` parent class.

This allows both classes to reuse common model properties and methods.

### 3. Encapsulation

The project uses private and protected variables to control access to data.

Getter methods are used to retrieve information from objects.

### 4. Polymorphism

Method overriding is used in both `PersonalPlan` and `ProPlan` classes.

Both classes provide their own implementation of the `display()` and `enterPrompt()` methods.

### 5. ArrayList

The `ArrayList<AIModel>` collection is used to store multiple subscription plan objects.

It allows the application to manage different plans dynamically.

### 6. instanceof and Type Casting

The `instanceof` operator is used to identify whether an object belongs to the `PersonalPlan` or `ProPlan` class.

Type casting is then used when accessing specific methods of those subclasses.

## Project Structure

The repository is organized into the following folders and files:

```text
AIModel/
│
├── Code/
│   ├── AIModel.java
│   ├── AIModel.class
│   │
│   ├── PersonalPlan.java
│   ├── PersonalPlan.class
│   │
│   ├── ProPlan.java
│   ├── ProPlan.class
│   │
│   ├── SubscriptionGUI.java
│   ├── SubscriptionGUI.class
│   │
│   └── plans.txt
│
├── Report/
│   └── Programming Coursework-03.pdf
│
└── README.md
```

## Description of Java Files

### 1. AIModel.java

This is the abstract parent class of the application.

It contains common properties shared by all subscription plans:

- Model name.
- Price.
- Parameter count.
- Context window.

It also includes getter methods and a token calculation method.

### 2. PersonalPlan.java

This class extends the `AIModel` class and represents an individual subscription plan.

It manages the number of remaining prompts and allows users to purchase additional prompts.

It also checks whether enough prompts are available and whether the total token usage is within the context window.

### 3. ProPlan.java

This class extends the `AIModel` class and represents a subscription plan designed for team collaboration.

It uses an ArrayList to store team members and provides methods to add and remove members.

It also supports prompt execution without a prompt limit, while checking the context window.

### 4. SubscriptionGUI.java

This is the main application file.

It uses Java Swing components such as JFrame, JLabel, JTextField, JButton, JTextArea, and JOptionPane to create the graphical interface.

It connects the different subscription plan classes and allows users to manage plans through the GUI.

### 5. plans.txt

This text file contains sample subscription plan information exported by the application.

It demonstrates how plan details can be stored in a readable text format.

## Technologies and Tools Used

| Technology / Tool | Purpose |
|---|---|
| Java | Main programming language |
| Java Swing | Developing the graphical user interface |
| BlueJ | Writing, compiling, and executing Java programs |
| ArrayList | Storing multiple subscription plans and team members |
| GitHub | Version control and source code storage |
| Text Files | Exporting and viewing subscription information |

## How to Run the Project

Follow these steps to run the AI Model Subscription Management System.

### Step 1: Install Java

Install the Java Development Kit (JDK) on your computer.

### Step 2: Download the Repository

Clone the repository using Git:

```bash
git clone https://github.com/rouniyarkritika4-lang/AIModel.git
```

### Step 3: Open the Code Folder

Navigate to the project directory:

```bash
cd AIModel/Code
```

### Step 4: Compile the Java Files

Compile all Java source files:

```bash
javac AIModel.java PersonalPlan.java ProPlan.java SubscriptionGUI.java
```

### Step 5: Run the Application

Execute the main application:

```bash
java SubscriptionGUI
```

The AI Model Subscription Management System graphical interface will open.

## Learning Outcomes

Through developing this project, I gained practical experience in:

- Understanding and implementing Object-Oriented Programming concepts.
- Creating abstract classes and subclasses.
- Applying inheritance and method overriding.
- Understanding polymorphism in Java.
- Using ArrayList to manage collections of objects.
- Developing graphical interfaces using Java Swing.
- Implementing event handling for GUI buttons.
- Performing token calculations and validation.
- Handling exceptions and invalid user inputs.
- Reading and writing information using text files.

## Conclusion

The AI Model Subscription Management System helped me develop a practical understanding of Java programming and Object-Oriented Programming concepts.

Through this project, I learned how to design an application using abstract classes, inheritance, encapsulation, and polymorphism. I also gained experience in developing graphical user interfaces using Java Swing, managing data with ArrayList, validating user inputs, and performing basic file operations.

Overall, this project strengthened my programming knowledge and improved my ability to apply theoretical concepts to a practical Java application.

---

**Developed by:** Kritika Rouniyar

**Programming Language:** Java

**Project:** AI Model Subscription Management System

**GitHub Repository:** https://github.com/rouniyarkritika4-lang/AIModel
