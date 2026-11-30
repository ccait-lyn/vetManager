# Vet Manager
Manages scheduling for a veterinary hospital. Adds and removes patient records and appointments as needed by the veterinary receptionist(s). Features queues, linked lists, and enumerator Java/Object Oriented Programming concepts. Also demonstrates interfaces, exception handling, and appointment management operations.

# Table of Contents
1. Project Title and Team Information<br>
2. Project Overview<br>
3. Key Features and Core Functions<br>
4. Software Requirements<br>
5. Getting Started / Installation and Operating Instructions<br>
6. Final UML Diagram<br>
7. Testing Checklist<br>
8. Known Issues / Limitations<br>
9. Future Enhancements<br>
10. Team Credits<br>
11. Development Records<br>
12. Bugs / Technical Problems Log<br>
13. Design Changes from Part 1<br>
14. References<br>

# Project Title and Team Information
Project Title: Veterinary Scheduling and Processing System<br>
Course: CSE 1325 - Object Oriented Programming<br>
Group Number: 1<br>
Course Section: 003<br>
Team Name: VETPET<br>
Submission Date: (To be updated before submitting)<br>
Team Members: Caitlyn Ly, Sara Craig, Afshine Keshwani, Ethan Ngo, Jacob Gomez, Kyle Crow, Noah Gallaway, Vaibhav Kone<br>

# Project Overview
The Veterinary Scheduling and Processing System (VSPS) is a database management system that stores, updates, and removes patient, and veterinarian records. The system will allow veterinary receptionists to record and access patient information for payments, patient medical history, reasons for visits, and appointment availability. Once the information is recorded, the system will match the patient with a veterinarian based on their schedule, specialty, and other factors. Emergency cases will by-pass needed information if immediate care is needed. The purpose of the VSPS is to provide a simple interface for veterinary receptionists to manage records more efficiently.<br>

Main Java Concepts:<br>
1. Classes / Objects: Patient_Info, Doctor_Info, Veternarian_Aid_BE, and other supporting classes manage the different components of the program.<br>
2. Constructors: Patient records are initialized with the needed information.<br>
3. Enumerators: Store all fixed-value fields of patient records.<br>
4. Linked Lists: Hold patient records.<br>
5. Queues: Stores appointments in order of urgency.<br>
6. Exception Handling: Ensures valid user inputs.<br>
7. File Handling: Enables the use of an external file to store data.<br>
8. GUI / Event Handling: Provides an easy-to-use interface for the user(s) to interact with.<br>

# Key Features / Core Functions
Requirement     |           Function                 |                 Description<br>
FR-1            |       getAppointmentRecords()      |       Displays all currently stored records.<br>
FR-2            |       addPatient()                 |       Creates a new patient record and adds it to the appointment queue and the patient records.<br>
FR-3            |       getDoctorRecords()           |       Displays all currently stored doctors.<br>
FR-4            |       addDoctor()                  |       Adds a new doctor to the doctor records.<br>
FR-5            |       removeDoctor()               |       Removes a doctor from the doctor records.<br>
FR-6            |       viewCurrentAppointment()     |       Displays the patient with the next appointment.<br>
FR-7            |       removeNextAppointment()      |       Removes the first appointment in the queue from the queue.<br>
FR-8            |       findFirstMatch()             |       Shows where a selected appointment is in the queue.<br>

Requirements-to-Implementation Mapping:<br>
Requirement     |               Supporting Class/ Method             |          GUI Access<br>
FR-1            |       Veternarian_Aid_BE.getAppointmentRecords()   |     Appointment History<br>
FR-2            |       Veternarian_Aid_BE.addPatient()              |     New Appointment<br>
FR-3            |       Veternarian_Aid_BE.getDoctorRecords()        |     Currently Staffed Veternarians<br>
FR-4            |       Veternarian_Aid_BE.addDoctor()               |     N/A<br>
FR-5            |       Veternarian_Aid_BE.removeDoctor()            |     N/A<br>
FR-6            |       Veternarian_Aid_BE.viewCurrentAppointment()  |     View All Appointments<br>
FR-7            |       Veternarian_Aid_BE.removeNextAppointment()   |     Remove Appointment<br>
FR-8            |       Veternarian_Aid_BE.findFirstMatch()          |     Find Patient<br>

# Software Requirements
Component             |              Requirement<br>
Programming Language  |  Java<br>
Java Development Kit  |  JDK 17<br>
IDE                   |  Eclipse IDE for Java Developers<br>
GUI Framework         |  Swing<br>
Operating System      |  Tested in Windows 11, (insert other versions here)<br>
External Libraries    |  None<br>

Main Java Classes:<br>
Class / Interface        |                            Responsibility<br>
Doctor_Info              |  Represents a doctor currently employed at the veterinarian hospital<br>
Patient_Info             |  Represents an animal patient at the veterinarian hospital<br>
Availability             |  Stores days that the hospital is open<br>
Behavior                 |  Stores common animal patient behaviors<br>
Species                  |  Stores the species of animals that the hospital admits<br>
ReasonForVisit           |  Stores the common reasons for admission to the hospital<br>
DoctorFileHandler        |  Provides methods relating to the external file storing the doctor information<br>
AppointmentQueue         |  Provides methods for the appointment queue<br>
GenLL                    |  Provides methods for storing patient records in linked list<br>
Veternarian_Aid_BE       |  Provides functions for the front end<br>
VetGUI                   |  Provides the Swing interface for the completed application<br>

# Getting Started / Installation and Operating Instructions
Step 1 - Extract the Project<br>
1. Extract the attached ZIP file<br>
2. Locate the src folder<br>
3. Confirm that the required files and resources are present<br>

Step 2 - Open the project in Eclipse<br>
1. Launch Eclipse IDE<br>
2. Select File -> Import<br>
3. Choose the appropriate option for importing an existing Java project<br>
4. Select the project folder<br>
5. Complete the import process<br>

Step 3 - Configure the Java Environment<br>
1. Confirm that the required JDK version is installed<br>
2. Configure the JDK in Eclipse<br>
3. Add any external libraries used by the application<br>
4. Verify that the project does not contain unresolved dependencies<br>

Step 4 - Run the Application<br>
1. Locate the main application class (VetGUI)<br>
2. Right-click the class in Eclipse<br>
3. Select Run As -> Java Application<br>
4. Confirm that the application launches successfully<br>

Step 5 - Verify Successful Execution<br>
After launching the final application, confirm that the main GUI appears and that all the Veterinarian Aid functions are available.<br>

How to Use the Software:<br>
This section explains how to use all major GUI functions.<br>

1. New Appointment<br>
Click on "Appointments", then "New Appointment". Enter the owner's name, the patient's name, and the patient's species, behavior, and reason for visit. Select a day to schedule the appointment, and check any related boxes in "Additional Information" that apply to the patient. Once complete, click "Confirm Registration".<br>

2. Remove Appointment<br>
Click on "Appointments", then "Remove Appointment". Enter the name of the owner and patient you wish to remove a patient for, then click "Find Patient".<br>

3. View All Appointments<br>
Click on "Appointments", then "View All Appointments". The current list of appointments will be displayed. When you are done viewing, select the "Back" button to return to the menu.<br>

4. Patient Records<br>
Click on "Patient Records". Enter the name of the owner and patient you wish to search for, then click on "Search Records".<br>

5. Veterinarian Records<br>
Click on "Veterinarian Records". A list of all currently staffed doctors and their specialties will be displayed. When you are done viewing, select the "Back" button to return to the menu.<br>

# Final UML Diagram
Final UML File: (attach UML diagram here)<br>

Major Classes and Relationships:<br>
Class / Component        |                  Relationship or Responsibility<br>
Doctor_Info              |  Represents a doctor currently employed at the veterinarian hospital<br>
Patient_Info             |  Represents an animal patient at the veterinarian hospital<br>
Availability             |  Stores days that the hospital is open<br>
Behavior                 |  Stores common animal patient behaviors<br>
Species                  |  Stores the species of animals that the hospital admits<br>
ReasonForVisit           |  Stores the common reasons for admission to the hospital<br>
DoctorFileHandler        |  Provides methods relating to the external file storing the doctor information<br>
AppointmentQueue         |  Provides methods for the appointment queue<br>
GenLL                    |  Provides methods for storing patient records in linked list<br>
Veternarian_Aid_BE       |  Provides functions for the front end<br>
VetGUI                   |  Provides the Swing interface for the completed application<br>

# Testing Checklist
Test ID    |    Requirement    |      Test Action      |        Expected Result          |      Actual Result / Status<br>


Testing Results:<br>
Total Test Cases Executed: (number)<br>
Passed: (number)<br>
Failed: (number)<br>
Unresolved Issues: (describe if any, otherwise put "none")<br>

# Known Issues / Limitations
(Write any limitations or issues here!)<br>

# Future Enhancements
(Write anything you would add if we had more time here!)<br>

# Team Credits
Member Name        |                                    Contributions<br>
Caitlyn Ly         |  Group Organization, Project Planning, UML Diagram, Veterinarian_Aid_BE, VetGUI, GenLL, Presentation<br>
Sara Craig         |  Project Planning, Software Design, Veterinarian_Aid_BE, AppointmentQueue, README<br>
Jacob Gomez        |  Initial Concept, Project Planning, Project Proposal, Patient_Info, Doctor_Info, Behavior, Species, Reason_For_Visit, Availability, AppointmentQueue<br>
Noah Gallaway      |  Project Planning, Software Requirements, VetGUI, Presentation<br>
Kyle Crow          |  Part 1 Pre-Submission Revisions<br>
Vaibhav Kone       |  Behavior, Species, Reason_For_Visit, Availability, Patient and Doctor Validation, File Handling, Backend Integration<br>
Afshine Keshwani   |  Project Planning<br>
Ethan Ngo          |  Project Planning, VetGUI, Software Testing, Veternarian_Aid_BE, AppointmentQueue<br>

# Development Records
Stage / Date      |                        Work Completed                           |           Important Decisions / Integration<br>
11/19/2026        |   Developed Patient and Doctor Info classes                     |  Created all needed functions and constructors<br>
11/22/2026        |   Created Enumerators and Back End classes                      |  Connected all currently uploaded classes to the back end<br>
11/23/2026        |   Minor enhancements to existing code, added GUI Class          |  Added exception handling and polished existing code<br>
11/27/2026        |   Created Linked List and Queue classes                         |  Implemented related functions for Linked Lists and Queues<br>
11/28/2026        |   Added File Handling, README, and minor fixes                  |  Began to focus on bug testing / fixing and documentation<br>
11/28/2026        |   Minor revisions to Back End, Queue, and GUI classes           |  More bug fixing / Polishing<br>
11/29/2026        |   More information added to README, Doctor methods added to GUI |  Finalizing remaining requirements<br> 

# Bugs / Technical Problems Log
Issue ID / Problem     |            Cause and Investigation             |     Solution / Verification<br>
BUG-01                 |  "Confirm" button not connected to Back End    |  Added missing Action Listener<br>
BUG-02                 |  "addPatient" does not add to patient history  |  Fixed GUI function name mismatch<br>

# Design Changes from Part 1
Original Design                |              Final Implementation              |             Reason / Effect<br>
"Surgery" Function             |  "Emergency" classification in patient record  |  Determines appointment queue priority<br>
"Available Doctors" Function   |  getDoctorRecords() in Back End                |  Displays all currently employed doctors<br>

# References
(Write any external references used here!)<br>
