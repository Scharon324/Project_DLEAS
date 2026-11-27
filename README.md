# Project Description

    Project Name: DLEAS

### Description:

DLEAS is a Java Swing-based application designed to serve as a main menu interface for various operations within an educational or administrative context. The application provides a structured layout with multiple menus, making it easy to navigate different functionalities.

DLEAS is a system designed to manage and track student placements in training courses. It records and stores detailed student information in a database and includes functionality for logging registrations and printing student details. This system streamlines the process of maintaining and accessing student records.

#### Key Features:

    User Interface:
    A clean and organized main window featuring a JLabel named MainMenuBox.
    A JMenuBar containing several JMenu items such as "Master Entry," "Users," "Students," "Reports," and "Help."

    Navigation:
    Each menu item is accompanied by sub-items (JMenuItem) representing specific actions or views.
    For instance, under the "Master Entry" menu, users can choose between "Course" and "Company," each associated with keyboard shortcuts for quick access.

    Action Handling:
    Each JMenuItem has an associated action listener that opens a new window (e.g., UsersRegistration, Course, etc.) when selected.
    This modular design allows for easy expansion and maintenance of the application.

    Layout Management:
    The layout is managed using GroupLayout, ensuring that the components are positioned consistently across different screen sizes.

#### Usage Example:

    Launch the application, which opens the main menu window.
    Navigate through the menus to select desired actions, such as "Course" under "Master Entry."
    Clicking on a menu item opens a new window for further interactions or data entry.

#### Technologies Used:

    Java Swing
    Event Handling (ActionListener)
    Layout Management (GroupLayout)