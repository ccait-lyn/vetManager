# Vet Manager
Manages scheduling for a veterinary hospital. Adds and removes patient records and appointments as needed by the veterinary receptionist(s). Demonstrates Java object-oriented programming concepts such as queues, linked lists, and enumerators. Also demonstrates interfaces, exception handling, and appointment management operations.

# Table of Contents
1. Project Title and Team Information<br>
2. Project Overview<br>
3. Key Features / Core Functions<br>
4. Software Requirements<br>
5. Getting Started / Installation and Operating Instructions<br>
6. How to Use the Software<br>
7. Final UML Diagram<br>
8. Testing Checklist<br>
9. Known Issues / Limitations<br>
10. Future Enhancements<br>
11. Team Credits<br>
12. References<br>

# 1. Project Title and Team Information
**Project Title:** Veterinary Scheduling and Processing System<br>
**Course:** CSE 1325 - Object Oriented Programming<br>
**Group Number:** 1<br>
**Course Section:** 003<br>
**Team Name:** VETPET<br>
**Submission Date:** December 1, 2026<br>
**Team Members:** Caitlyn Ly, Sara Craig, Afshine Keshwani, Ethan Ngo, Jacob Gomez, Kyle Crow, Noah Gallaway, Vaibhav Kone<br>

# 2. Project Overview
The **Veterinary Scheduling and Processing System (VSPS)** is a database management system that allows users to create patient records, schedule and remove appointments, assign patients to veterinarians, and add or remove veterinarians. The system allows veterinary receptionists to record and access patient information, appointment history, insurance coverage, reasons for visits, and appointment availability. Once the information is recorded, the system will match the patient with a veterinarian based on their schedule, specialty, and other patient requirements. Emergency cases will bypass required information if immediate care is needed. The purpose of the VSPS is to provide a simple interface for veterinary receptionists to manage records, coordinate appointments, and improve the efficiency of overall operations.<br>

**Main Java Concepts:**<br>
1. **Classes / Objects:** Patient_Info, Doctor_Info, Veternarian_Aid_BE, and other supporting classes manage the different components of the program.<br>
2. **Constructors:** Patient records are initialized with the needed information.<br>
3. **Enumerators:** Store all fixed-value fields of patient records.<br>
4. **Linked Lists:** Hold patient records.<br>
5. **Queues:** Stores appointments in FIFO order.<br>
6. **Exception Handling:** Ensures valid user inputs.<br>
7. **File Handling:** Enables the use of an external file to store data.<br>
8. **GUI / Event Handling:** Provides an easy-to-use interface for the user(s) to interact with.<br>
9. **Encapsulation:** Uses private variables, getters, and setters to control access to patient and veterinarian information.
10. **Input Validation:** Checks user input and provides appropriate feedback when required information is missing or invalid.

# 3. Key Features / Core Functions
*Requirement     |           Function                 |                 Description*<br>
**FR-1**            |       View All Appointments()      |       Displays all appointments currently stored in the appointment queue.<br>
**FR-2**            |       Register Patient()           |       Creates a new patient record and adds it to the appointment queue and the patient records.<br>
**FR-3**            |       View Veterinarian Records()  |       Displays all currently staffed veterinarians and their info.<br>
**FR-4**            |       	Add Veterinarian()         |       Adds a new veterinarian to the veterinarian records and updates the external file.<br>
**FR-5**            |       	Remove Veterinarian	()     |       Removes a veterinarian from the veterinarian records and updates the external file.<br>
**FR-6**            |       Processing Patients()        |       Displays the patient with the next appointment and identifies a compatible veterinarian, then clears the appointment, allowing for the next appointment to be selected.<br>
**FR-7**            |       Remove Appointment()         |       Removes the appointment from the queue after asking for the correct information.<br>
**FR-8**            |      Search Patient Records()     |       Searches for a selected patient then displays all appointment records of that patient.<br>

**Requirements-to-Implementation Mapping:**<br>
*Requirement     |               Supporting Class/ Method             |          GUI Access*<br>
**FR-1**            |      VetGUI.refreshRegisteredAppointments()   |     View All Appointments<br>
**FR-2**            |       Veternarian_Aid_BE.addPatient()              |     New Appointment<br>
**FR-3**            |       Veternarian_Aid_BE.getDoctorRecords()        |     	Veterinarian Records<br>
**FR-4**            |       Veternarian_Aid_BE.addDoctor()               |    Manage Doctors -> Add Doctor<br>
**FR-5**            |       Veternarian_Aid_BE.removeDoctor()            |     Manage Doctors -> Remove Doctor<br>
**FR-6**            |      Veternarian_Aid_BE.assignNextPatient()  |     Process Patient<br>
**FR-7**            |       Veternarian_Aid_BE.removeAppointment()   |     Remove Appointment<br>
**FR-8**            |      Veternarian_Aid_BE.getAppointmentRecords()          |     Patient Records<br>

# 4. Software Requirements
*Component             |              Requirement*<br>
Programming Language  |  Java<br>
Java Development Kit  |  JDK 17<br>
IDE                   |  Eclipse IDE for Java Developers, VS Code<br>
GUI Framework         |  Swing<br>
Operating System      |  Tested in Windows 11, macOS 27 Golden Gate<br>
External Libraries    |  None<br>

**Main Java Classes:**<br>
*Class / Interface        |                            Responsibility*<br>
**Doctor_Info**              |  Represents a doctor currently employed at the veterinary hospital<br>
**Patient_Info**             |  Represents an animal patient at the veterinary hospital<br>
**Availability**             |  Stores days that the hospital is open<br>
**Behavior**                 |  Stores common animal patient behaviors<br>
**Species**                  |  Stores the species of animals that the hospital admits<br>
**reasonForVisit**           |  Stores the common reasons for admission to the hospital<br>
**DoctorFileHandler**        |  Provides methods relating to the external file storing the doctor information<br>
**PatientFileHandler**       |  Provides methods for saving and loading patient records and the appointment queue to and from external files<br>
**AppointmentQueue**         |  Provides methods for the appointment queue<br>
**GenLL**                    |  Provides methods for storing patient records in linked list<br>
**Veternarian_Aid_BE**       |  Provides functions for the front end<br>
**VetGUI**                   |  Provides the Swing interface for the completed application<br>

# 5. Getting Started / Installation and Operating Instructions
**Step 1 - Extract the Project**<br>
1. Extract the attached ZIP file<br>
2. Locate the src folder<br>
3. Confirm that the required files and resources are present<br>

**Step 2 - Open the project in Eclipse**<br>
1. Launch Eclipse IDE<br>
2. Select File -> Import<br>
3. Choose the appropriate option for importing an existing Java project<br>
4. Select the project folder<br>
5. Complete the import process<br>

**Step 3 - Configure the Java Environment**<br>
1. Confirm that the required JDK version 17 is installed<br>
2. Configure the JDK in Eclipse<br>
3. Add any external libraries used by the application<br>
4. Verify that the project does not contain unresolved dependencies<br>

**Step 4 - Run the Application**<br>
1. Locate the main application class (VetGUI)<br>
2. Right-click the class in Eclipse<br>
3. Select Run As -> Java Application<br>
4. Confirm that the application launches successfully<br>

**Step 5 - Verify Successful Execution**<br>
After launching the final application, confirm that the main GUI appears and that all the Veterinarian Aid functions are available.<br>

# 6. How to Use the Software
This section explains how to use all major GUI functions.<br>

1. **View All Appointments (FR-1)**<br>
Click on "Appointments", then "View All Appointments". The list of registered appointments will be displayed along with the information associated with each appointment. When finished viewing, select the "Back" button to return to the appointment menu.

2. **Register Patient (FR-2)**<br>
Click on "Appointments", then "New Appointment". Enter the owner's name, the patient's name, and select the patient's species, behavior, reason for visit, and available day. Check any boxes under "Additional Information" that apply to the patient. Once complete, click "Confirm Registration". A confirmation message will appear, and the appointment will be added to the appointment queue and patient records.<br>

3. **View Veterinarian Records (FR-3)**<br>
Click on "Manage Doctors". A list of all currently staffed veterinarians will be displayed, including their species experience, handled behaviors, availability, qualifications, and number of patients helped. Select the "Back" button to return to the main menu.<br>

4. **Add Veterinarian (FR-4)**<br>
Click on "Manage Doctors", then "Add Doctor". Enter the veterinarian's name and select their species experience, handled behaviors, and available days. Multiple options can be selected for each category. Check any applicable boxes for insurance, surgical qualifications, and dental qualifications. Click "Confirm" to add the veterinarian to the system and save their information to the external file.<br>

5. **Remove Veterinarian (FR-5)**<br>
Click on "Manage Doctors", then "Remove Doctor". Select the veterinarian you wish to remove from the dropdown menu. Click "Remove Doctor", then select "Yes" in the confirmation window. The veterinarian will be removed from the system, and the external file will be updated.<br>

6. **Process Patient (FR-6)**<br>
Click on "Process Patient". The information of the next patient in the appointment queue will be displayed. Click "Find Compatible Doctors" to identify veterinarians who can treat the patient. Select a veterinarian from the dropdown menu, then click "Process Patient". The patient's appointment will be removed from the queue, the selected veterinarian's patients-helped counter will increase, and the next patient's information will be displayed. If no compatible veterinarians are found, the patient cannot be processed until a compatible veterinarian is available.<br>

7. **Remove Appointment (FR-7)**<br>
Click on "Appointments", then "Remove Appointment". Enter the owner's name and the patient's name associated with the appointment you wish to remove. Click "Find Patient" to locate the appointment.<br>

8. **Search Patient Records (FR-8)**<br>
Click on "Patient Records". Enter the owner's name and the patient's name, then click "Search Records". All matching appointment records will be displayed. If no matching records are found, the system will notify the user. Select the "Back" button to return to the main menu.<br>

# 7. Final UML Diagram
**Final UML File:** Group1_FinalUML.pdf *(can be found in the .zip file of the project submission)*<br>

**Major Classes and Relationships:**<br>
*Class / Component        |                  Relationship or Responsibility*<br>
Doctor_Info              |  Represents a doctor currently employed at the veterinary hospital<br>
Patient_Info             |  Represents an animal patient at the veterinary hospital<br>
Availability             |  Stores days that the hospital is open<br>
Behavior                 |  Stores common animal patient behaviors<br>
Species                  |  Stores the species of animals that the hospital admits<br>
reasonForVisit           |  Stores the common reasons for admission to the hospital<br>
DoctorFileHandler        |  Provides methods relating to the external file storing the doctor information<br>
PatientFileHandler       |  Provides methods for saving and loading patient records and the appointment queue to and from external files<br>
AppointmentQueue         |  Provides methods for the appointment queue<br>
GenLL                    |  Provides methods for storing patient records in linked list<br>
Veternarian_Aid_BE       |  Provides functions for the front end<br>
VetGUI                   |  Provides the Swing interface for the completed application<br>

# 8. Testing Checklist
*Test ID/Requirement    |      Test Action      |        Expected Result          |      Actual Result / Status*<br>
**TC-01 / FR-1**	|Register two appointments and select View All Appointments.	|Both appointments are displayed. |	Both Show/Pass<br>
**TC-02 / FR-2**	| Register a patient named Max with owner John Smith and valid patient information.	|Patient is added to the queue and patient records. |Added to queue and records/Pass<br>
**TC-03 / FR-3**	|Select Manage Doctors.	|All currently staffed veterinarians and their information are displayed.	|All doctors in file are shown/Pass<br>
**TC-04 / FR-4**	|Add a veterinarian named Dr. Test with valid qualifications and availability.	|Veterinarian appears in the records and doctors.txt is updated.	|Dr. Test is shown and added to the file/Pass<br>
**TC-05 / FR-5**	|Select Dr. Test from Remove Doctor and confirm removal.	|Veterinarian is removed from the records and external file.|	Doctor is removed but requires a refresh of the list/Semi-Pass<br>
**TC-06 / FR-6**	|Find compatible doctors for the next patient, select one, and process the patient. |Patient leaves the queue and the selected doctor's counter increases by one.|Both happen and are updated/Pass<br>
**TC-07 / FR-7**	|Locate and remove an appointment using the owner and patient names.	|Selected appointment is removed from the queue.|	Pending<br>
**TC-08 / FR-8**	|Search for John Smith and Max after registering multiple visits.	|All matching appointment records are displayed.|	shows just the appointments of John Smith/Pass<br>

**Invalid-input Testing**<br>
**TC-09 / FR-2**	|Leave the owner's name blank and confirm registration.	|Error message appears and appointment is not created.|	Error is printed and not added/Pass<br>
**TC-10 / FR-4**	|Attempt to add a veterinarian without selecting species experience.|	Error message appears and veterinarian is not added.|	Error is printed and not added/Pass<br>
**TC-11 / FR-8**	|Search for a nonexistent patient.|	No matching records message appears.|	Message appears/Pass<br>
**TC-12 / FR-6**	|Open Process Patient with an empty appointment queue.|	No patient is available and processing is disabled.|	Error is shown/Pass<br>
**TC-13 / FR-6**	|Attempt to find doctors for a patient with no compatible veterinarians.|	No compatible doctors are found and processing is prevented.|	This happens and a new doctor must be made/hired/Pass<br>
**TC-14 / FR-8**	|Leave the patient name blank and select Search Records.|	Error message appears requesting the required information. |Error is printed/Pass<br>

## Testing Results<br>
**Total Test Cases:** 14<br>
**Executed:** 13<br>
**Passed:** 12<br>
**Semi-Pass:** 1<br>
**Failed:** 0<br>
**Pending:** 1<br>
**Unresolved Issues:** When no doctor is compatible with the next patient, the queue is blocked until a compatible doctor is hired.<br>

# 9. Known Issues / Limitations
1. The current appointment queue is saved in a text file and loaded back up each time the user starts the program, so if the file is modified with incorrect formatting, there could be errors when loading that information.<br>
2. If no compatible veterinarian is found for a patient, the appointment cannot be processed until a compatible veterinarian is available.<br>
3. Veterinarian records depend on an external text file. Missing or incorrectly formatted files may prevent veterinarian information from loading correctly.<br>


# 10. Future Enhancements
In the future, there are many enhancements we could make, including but not limited to:
- Payments<br>
- Doctor ratings<br>
- A waiting time for doctors with more accurate real-world time slots instead of just days<br>
- A notification alerting doctors of new appointments<br>
- A unique ID for patients allowing for an easier search instead of searching by name<br>



# 11. Team Credits
*Member Name        |                                    Contributions*<br>
**Caitlyn Ly**         |  Group Organization, Project Planning, UML Diagram, Veternarian_Aid_BE, VetGUI, GenLL, Presentation<br>
**Sara Craig**         |  Project Planning, Software Design, Veternarian_Aid_BE, AppointmentQueue, README<br>
**Jacob Gomez**        |  Initial Concept, Project Planning, Project Proposal, Patient_Info, Doctor_Info, Behavior, Species, reasonForVisit, Availability, AppointmentQueue<br>
**Noah Gallaway**      |  Project Planning, Software Requirements, Veternarian_Aid_BE, VetGUI, Presentation, README<br>
**Kyle Crow**          |  Part 1 Pre-Submission Revisions, Software Testing<br>
**Vaibhav Kone**       |  Behavior, Species, reasonForVisit, Availability, Patient and Doctor Validation, File Handling, Backend Integration<br>
**Afshine Keshwani**   |  Patient History Search, Appointment Cancellation, GUI and Backend Implementation, Error Handling, Input Validation, and Emergency Patient Prioritization<br>
**Ethan Ngo**          |  Project Planning, VetGUI, Software Testing, Veternarian_Aid_BE, and AppointmentQueue<br>

## Development Records
*Stage / Date      |                        Work Completed                           |           Important Decisions / Integration*<br>
**11/19/2026**        |   Developed Patient and Doctor Info classes                     |  Created all needed functions and constructors<br>
**11/22/2026**        |   Created Enumerators and Back End classes                      |  Connected all currently uploaded classes to the back end<br>
**11/23/2026**        |   Minor enhancements to existing code, added GUI Class          |  Added exception handling and polished existing code<br>
**11/27/2026**        |   Created Linked List and Queue classes                         |  Implemented related functions for Linked Lists and Queues<br>
**11/28/2026**        |   Added File Handling, README, and minor fixes                  |  Began to focus on bug testing / fixing and documentation<br>
**11/28/2026**        |   Minor revisions to Back End, Queue, and GUI classes           |  More bug fixing / Polishing<br>
**11/29/2026**        |   More information added to README, Doctor methods added to GUI |  Finalizing remaining requirements<br> 
**11/30/2026**        |   Added emergency priority for queue, Process Next Appointment feature | Finalized version of Vet Manager

## Bugs / Technical Problems Log
*Issue ID / Problem     |            Cause and Investigation             |     Solution / Verification*<br>
**BUG-01**                 |  "Confirm" button not connected to Back End    |  Added missing Action Listener<br>
**BUG-02**                 |  "addPatient" does not add to patient history  |  Fixed GUI function name mismatch<br>
**BUG-03**                 |  Appointment queue incorrectly displayed records |   Fixed GUI disconnect with the queue backend display method 

## Design Changes from Part 1
*Original Design                |              Final Implementation              |             Reason / Effect*<br>
**"Surgery" Function**             |  "Emergency" classification in patient record  |  Determines appointment queue priority<br>
**"Available Doctors" Function**   |  getDoctorRecords() in Back End                |  Displays all currently employed doctors<br>

# 12. References
[1] GeeksforGeeks, "UML Class Diagram," Oct. 21, 2026. [Online]. Available: https://www.geeksforgeeks.org/system-design/unified-modeling-language-uml-class-diagrams/. [Accessed: Nov. 30, 2026].<br>
[2] Oracle, "Interface Set," Java Platform, Standard Edition 8 API Specification. [Online]. Available: https://docs.oracle.com/javase/8/docs/api/java/util/Set.html. [Accessed: Nov. 30, 2026].<br>
[3] Oracle, "Class EnumSet," Java Platform, Standard Edition 8 API Specification. [Online]. Available: https://docs.oracle.com/javase/8/docs/api/java/util/EnumSet.html. [Accessed: Nov. 30, 2026].<br>
[4] Oracle, "Class HashSet," Java Platform, Standard Edition 8 API Specification. [Online]. Available: https://docs.oracle.com/javase/8/docs/api/java/util/HashSet.html. [Accessed: Nov. 30, 2026]. <br>
[5] Oracle, "Package java.awt," Java Platform, Standard Edition 8 API Specification. [Online]. Available: https://docs.oracle.com/javase/8/docs/api/java/awt/package-summary.html. [Accessed: Nov. 30, 2026]. <br>