import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.io.FileNotFoundException;
import java.util.HashSet;
import java.util.Set;
public class VetGUI {

	// Cohesive clinic color palette
	private static final Color APP_BG = new Color(241, 245, 249);
	private static final Color SURFACE_BG = Color.WHITE;
	private static final Color SIDEBAR_BG = new Color(15, 41, 66);
	private static final Color SIDEBAR_ACCENT = new Color(56, 189, 248);
	private static final Color SECONDARY_BTN = new Color(226, 232, 240);
	private static final Color TEXT_PRIMARY = new Color(15, 23, 42);
	private static final Color BORDER_COLOR = new Color(203, 213, 225);

	// Typography
	private static final Font LOGO_FONT = new Font("SansSerif", Font.BOLD, 42);
	private static final Font TITLE_FONT = new Font("SansSerif", Font.BOLD, 24);
	private static final Font MENU_BTN_FONT = new Font("SansSerif", Font.BOLD, 16);
	private static final Font ACTION_BTN_FONT = new Font("SansSerif", Font.BOLD, 14);
	private static final Font LABEL_FONT = new Font("SansSerif", Font.BOLD, 13);
	private static final Font INPUT_FONT = new Font("SansSerif", Font.PLAIN, 14);
	private static final Font MONO_FONT = new Font("Monospaced", Font.PLAIN, 13);

	// Info for patients
	private static JTextField ownerName, patientName;
	private static JTextField removeOwnerName, removePatientName;

	// Backend that stores the appointments
	private static Veternarian_Aid_BE backend;

	// Display area for the Registered appointments screen
	private static JTextArea registeredArea;

	// Display area for the Veternarian Records screen
	private static JTextArea doctorArea;

	// Inputs and display area for the Patient Records search screen
	private static JTextField searchOwnerName, searchPatientName;
	private static JTextArea patientHistoryArea;
	
	// Inputs and display area for the Remove Appointments search screen
	private static JTextArea foundPatientArea;

	private static JComboBox<Species> speciesbox;
	private static JComboBox<Behavior> behaviorbox;
	private static JComboBox<reasonForVisit> reasonForVisitbox;
	private static JComboBox<Availability> availabilitybox;
	private static JCheckBox insurance, vaccinated, emergency;

	public static void main(String[] args) {

		try 
		{
			backend = new Veternarian_Aid_BE();
		}
		catch (IllegalStateException ex) 
		{
			JOptionPane.showMessageDialog(
				null,
				ex.getMessage(),
				"Error Loading Records",
				JOptionPane.ERROR_MESSAGE
			);
			return;
		}


		applyLookAndFeel();

		// Creates the app window.
		JFrame frame = new JFrame("Veterinary Scheduling and Processing System");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(760, 540);
		frame.setMinimumSize(new Dimension(680, 480));
		frame.getContentPane().setBackground(APP_BG);

		// Cardlayout for making diffrent windows
		CardLayout cardLayout = new CardLayout();
		JPanel mainPanel = new JPanel(cardLayout);
		mainPanel.setBackground(APP_BG);

		// SCREEN 1: Main Menu
		JPanel screen1 = new JPanel(new GridLayout(1, 2));
		screen1.setBackground(APP_BG);

		// LEFT SIDE OF SCREEN 1: Logo
		JPanel leftPanel = new JPanel(new GridBagLayout());
		JLabel Text = new JLabel("VSPS");
		JLabel subtitle1 = new JLabel("Veterinary Care Portal");
		styleSidebar(leftPanel, Text, subtitle1);

		GridBagConstraints side1Gbc = new GridBagConstraints();
		side1Gbc.gridx = 0;
		side1Gbc.gridy = 0;
		leftPanel.add(Text, side1Gbc);
		side1Gbc.gridy = 1;
		side1Gbc.insets = new Insets(6, 0, 0, 0);
		leftPanel.add(subtitle1, side1Gbc);

		// RIGHT SIDE OF SCREEN 1: Main Menu Options
		JPanel rightPanel = new JPanel(new GridBagLayout());
		rightPanel.setBackground(APP_BG);
		JPanel buttonPanel = new JPanel(new GridLayout(4, 1, 10, 18));
		buttonPanel.setBackground(APP_BG);

		JButton P1B1 = new JButton("Appointments");
		styleSecondaryButton(P1B1, MENU_BTN_FONT);
		
		JButton P1B2 = new JButton("Process Next Patient");
		styleSecondaryButton(P1B2, MENU_BTN_FONT);

		JButton P1B3 = new JButton("Manage Doctors");
		styleSecondaryButton(P1B3, MENU_BTN_FONT);

		JButton P1B4 = new JButton("Patient Records");
		styleSecondaryButton(P1B4, MENU_BTN_FONT);

		buttonPanel.setPreferredSize(new Dimension(260, 320));
		buttonPanel.add(P1B1);
		buttonPanel.add(P1B2);
		buttonPanel.add(P1B4);
		buttonPanel.add(P1B3);

		rightPanel.add(buttonPanel);

		screen1.add(leftPanel);
		screen1.add(rightPanel);

		// SCREEN 2: Appointment Page Menu
		JPanel screen2 = new JPanel(new GridLayout(1, 2));
		screen2.setBackground(APP_BG);

		// LEFT SIDE OF SCREEN 2: Logo
		JPanel leftPanel1 = new JPanel(new GridBagLayout());
		JLabel Text1 = new JLabel("VSPS");
		JLabel subtitle2 = new JLabel("Appointment Management");
		styleSidebar(leftPanel1, Text1, subtitle2);

		GridBagConstraints side2Gbc = new GridBagConstraints();
		side2Gbc.gridx = 0;
		side2Gbc.gridy = 0;
		leftPanel1.add(Text1, side2Gbc);
		side2Gbc.gridy = 1;
		side2Gbc.insets = new Insets(6, 0, 0, 0);
		leftPanel1.add(subtitle2, side2Gbc);

		// RIGHT SIDE OF SCREEN 2: Appointment Options
		JPanel rightPanel1 = new JPanel(new GridBagLayout());
		rightPanel1.setBackground(APP_BG);
		JPanel buttonPanel1 = new JPanel(new GridLayout(4, 1, 10, 18));
		buttonPanel1.setBackground(APP_BG);

		JButton P2B1 = new JButton("New Appointment");
		styleSecondaryButton(P2B1, MENU_BTN_FONT);

		JButton P2B2 = new JButton("Remove Appointment");
		styleSecondaryButton(P2B2, MENU_BTN_FONT);

		JButton P2B3 = new JButton("Current Appointments");
		styleSecondaryButton(P2B3, MENU_BTN_FONT);

		JButton P2B4 = new JButton("Back to Main Menu");
		styleSecondaryButton(P2B4, MENU_BTN_FONT);

		buttonPanel1.setPreferredSize(new Dimension(260, 320));
		buttonPanel1.add(P2B1);
		buttonPanel1.add(P2B2);
		buttonPanel1.add(P2B3);
		buttonPanel1.add(P2B4);

		rightPanel1.add(buttonPanel1);

		screen2.add(leftPanel1);
		screen2.add(rightPanel1);

		// SCREEN 3: Adding New Patient
		JPanel screen3 = new JPanel(new BorderLayout(15, 15));
		screen3.setBackground(APP_BG);
		screen3.setBorder(createScreenPadding());
		JLabel pageTitle = new JLabel("New Appointment", SwingConstants.CENTER);
		stylePageTitle(pageTitle);
		screen3.add(pageTitle, BorderLayout.NORTH);

		// INPUT FIELDS
		JPanel newInputPanel = new JPanel(new GridLayout(3, 2, 16, 14));
		newInputPanel.setBackground(SURFACE_BG);
		newInputPanel.setBorder(createCardBorder("Patient Information"));

		// OWNER NAME
		JPanel ownerPanel = new JPanel(new BorderLayout(5, 5));
		ownerPanel.setBackground(SURFACE_BG);
		JLabel ownerLabel = new JLabel("Owner Name:");
		styleFieldLabel(ownerLabel);
		ownerPanel.add(ownerLabel, BorderLayout.NORTH);
		ownerName = new JTextField();
		styleTextField(ownerName);
		ownerPanel.add(ownerName, BorderLayout.CENTER);

		// PATIENT NAME
		JPanel patientPanel = new JPanel(new BorderLayout(5, 5));
		patientPanel.setBackground(SURFACE_BG);
		JLabel patientLabel = new JLabel("Patient Name:");
		styleFieldLabel(patientLabel);
		patientPanel.add(patientLabel, BorderLayout.NORTH);
		patientName = new JTextField();
		styleTextField(patientName);
		patientPanel.add(patientName, BorderLayout.CENTER);

		// COMBO BOX'S
		JPanel speciesPanel = new JPanel(new BorderLayout(5, 5));
		speciesPanel.setBackground(SURFACE_BG);
		JLabel speciesLabel = new JLabel("Species:");
		styleFieldLabel(speciesLabel);
		speciesPanel.add(speciesLabel, BorderLayout.NORTH);
		speciesbox = new JComboBox<>(Species.values());
		styleComboBox(speciesbox);
		speciesPanel.add(speciesbox, BorderLayout.CENTER);

		JPanel behaviorPanel = new JPanel(new BorderLayout(5, 5));
		behaviorPanel.setBackground(SURFACE_BG);
		JLabel behaviorLabel = new JLabel("Behavior:");
		styleFieldLabel(behaviorLabel);
		behaviorPanel.add(behaviorLabel, BorderLayout.NORTH);
		behaviorbox = new JComboBox<>(Behavior.values());
		styleComboBox(behaviorbox);
		behaviorPanel.add(behaviorbox, BorderLayout.CENTER);

		JPanel reasonPanel = new JPanel(new BorderLayout(5, 5));
		reasonPanel.setBackground(SURFACE_BG);
		JLabel reasonLabel = new JLabel("Reason for Visit:");
		styleFieldLabel(reasonLabel);
		reasonPanel.add(reasonLabel, BorderLayout.NORTH);
		reasonForVisitbox = new JComboBox<>(reasonForVisit.values());
		styleComboBox(reasonForVisitbox);
		reasonPanel.add(reasonForVisitbox, BorderLayout.CENTER);

		JPanel availabilityPanel = new JPanel(new BorderLayout(5, 5));
		availabilityPanel.setBackground(SURFACE_BG);
		JLabel availabilityLabel = new JLabel("Availability:");
		styleFieldLabel(availabilityLabel);
		availabilityPanel.add(availabilityLabel, BorderLayout.NORTH);
		availabilitybox = new JComboBox<>(Availability.values());
		styleComboBox(availabilitybox);
		availabilityPanel.add(availabilitybox, BorderLayout.CENTER);

		newInputPanel.add(ownerPanel);
		newInputPanel.add(patientPanel);
		newInputPanel.add(speciesPanel);
		newInputPanel.add(behaviorPanel);
		newInputPanel.add(reasonPanel);
		newInputPanel.add(availabilityPanel);

		// CHECKBOXES
		JPanel checkBoxPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 28, 8));
		checkBoxPanel.setBackground(SURFACE_BG);
		checkBoxPanel.setBorder(createCardBorder("Additional Information"));
		insurance = new JCheckBox("Insurance");
		vaccinated = new JCheckBox("Vaccinated");
		emergency = new JCheckBox("Emergency");
		styleCheckBox(insurance);
		styleCheckBox(vaccinated);
		styleCheckBox(emergency);
		checkBoxPanel.add(insurance);
		checkBoxPanel.add(vaccinated);
		checkBoxPanel.add(emergency);

		// CENTER PANEL
		JPanel centerPanel = new JPanel(new BorderLayout(10, 16));
		centerPanel.setBackground(APP_BG);
		centerPanel.add(newInputPanel, BorderLayout.CENTER);
		centerPanel.add(checkBoxPanel, BorderLayout.SOUTH);
		screen3.add(centerPanel, BorderLayout.CENTER);

		// CONFIRM BUTTON
		JButton confirmButton = new JButton("Confirm Registration");
		stylePrimaryButton(confirmButton, ACTION_BTN_FONT);
		JButton backButtonP3 = new JButton("Back");
		styleSecondaryButton(backButtonP3, ACTION_BTN_FONT);
		JPanel confirmPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 14, 4));
		confirmPanel.setBackground(APP_BG);
		confirmPanel.add(backButtonP3);
		confirmPanel.add(confirmButton);
		screen3.add(confirmPanel, BorderLayout.SOUTH); // this code needs a back end to write to the file we open

		// SCREEN 4: Remove Patient
		JPanel screen4 = new JPanel(new BorderLayout(15, 15));
		screen4.setBackground(APP_BG);
		screen4.setBorder(createScreenPadding());
		JLabel pageTitleP4 = new JLabel("Remove Appointment", SwingConstants.CENTER);
		stylePageTitle(pageTitleP4);
		screen4.add(pageTitleP4, BorderLayout.NORTH);

		// INPUT PANEL
		JPanel RemovePanel = new JPanel(new GridLayout(1, 2, 16, 14));
		RemovePanel.setBackground(SURFACE_BG);
		RemovePanel.setBorder(createCardBorder("Patient Information"));

		// OWNER AND PATIENT FIELDS
		JPanel removeOwnerPanel = new JPanel(new BorderLayout(5, 5));
		removeOwnerPanel.setBackground(SURFACE_BG);
		JLabel removeOwnerLabel = new JLabel("Owner Name:");
		styleFieldLabel(removeOwnerLabel);
		removeOwnerPanel.add(removeOwnerLabel, BorderLayout.NORTH);
		removeOwnerName = new JTextField();
		styleTextField(removeOwnerName);
		removeOwnerPanel.add(removeOwnerName, BorderLayout.CENTER);

		JPanel RemovePatientPanel = new JPanel(new BorderLayout(5, 5));
		RemovePatientPanel.setBackground(SURFACE_BG);
		JLabel removePatientLabel = new JLabel("Patient Name:");
		styleFieldLabel(removePatientLabel);
		RemovePatientPanel.add(removePatientLabel, BorderLayout.NORTH);
		removePatientName = new JTextField();
		styleTextField(removePatientName);
		RemovePatientPanel.add(removePatientName, BorderLayout.CENTER);

		RemovePanel.add(removeOwnerPanel);
		RemovePanel.add(RemovePatientPanel);

		// FOUND PATIENT DISPLAY
		JPanel foundPatientPanel = new JPanel(new BorderLayout());
		foundPatientPanel.setBackground(SURFACE_BG);
		foundPatientPanel.setBorder(createCardBorder("Found Patient"));
		foundPatientArea = new JTextArea(6, 25);
		foundPatientArea.setEditable(false);
		foundPatientArea.setLineWrap(true);
		foundPatientArea.setWrapStyleWord(true);
		styleTextArea(foundPatientArea, MONO_FONT);
		JScrollPane scrollPane = new JScrollPane(foundPatientArea);
		scrollPane.setBorder(BorderFactory.createLineBorder(BORDER_COLOR, 1));
		foundPatientPanel.add(scrollPane, BorderLayout.CENTER);

		// CENTER PANEL
		JPanel removeCenterPanel = new JPanel(new BorderLayout(10, 16));
		removeCenterPanel.setBackground(APP_BG);
		removeCenterPanel.add(RemovePanel, BorderLayout.NORTH);
		removeCenterPanel.add(foundPatientPanel, BorderLayout.CENTER);
		screen4.add(removeCenterPanel, BorderLayout.CENTER);

		// FIND BUTTON
		JButton FindButton = new JButton("Find Patient");
		stylePrimaryButton(FindButton, ACTION_BTN_FONT);
		JButton backButtonP4 = new JButton("Back");
		styleSecondaryButton(backButtonP4, ACTION_BTN_FONT);
		JPanel FindPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 14, 4));
		FindPanel.setBackground(APP_BG);
		FindPanel.add(backButtonP4);
		FindPanel.add(FindButton);
		screen4.add(FindPanel, BorderLayout.SOUTH); // this code needs a backend or function to find it after getting the info from the person

		// SCREEN 5: Registered Appointments
		JPanel screen5 = new JPanel(new BorderLayout(15, 15));
		screen5.setBackground(APP_BG);
		screen5.setBorder(createScreenPadding());
		JLabel pageTitleP5 = new JLabel("Registered Appointments", SwingConstants.CENTER);
		stylePageTitle(pageTitleP5);
		screen5.add(pageTitleP5, BorderLayout.NORTH);

		// DISPLAY AREA
		JPanel registeredPanel = new JPanel(new BorderLayout());
		registeredPanel.setBackground(SURFACE_BG);
		registeredPanel.setBorder(createCardBorder("Appointments"));
		registeredArea = new JTextArea();
		registeredArea.setEditable(false);
		registeredArea.setLineWrap(true);
		registeredArea.setWrapStyleWord(true);
		styleTextArea(registeredArea, MONO_FONT);
		JScrollPane registeredScroll = new JScrollPane(registeredArea);
		registeredScroll.setBorder(BorderFactory.createLineBorder(BORDER_COLOR, 1));
		registeredPanel.add(registeredScroll, BorderLayout.CENTER);
		screen5.add(registeredPanel, BorderLayout.CENTER);

		// BACK BUTTON
		JButton backButtonP5 = new JButton("Back");
		styleSecondaryButton(backButtonP5, ACTION_BTN_FONT);
		JPanel registeredButtonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 14, 4));
		registeredButtonPanel.setBackground(APP_BG);
		registeredButtonPanel.add(backButtonP5);
		screen5.add(registeredButtonPanel, BorderLayout.SOUTH);

		
		// SCREEN 6: Veternarian Records
		JPanel screen6 = new JPanel(new BorderLayout(15, 15));
		screen6.setBackground(APP_BG);
		screen6.setBorder(createScreenPadding());
		JLabel pageTitleP6 = new JLabel("Manage Doctors", SwingConstants.CENTER);
		stylePageTitle(pageTitleP6);
		screen6.add(pageTitleP6, BorderLayout.NORTH);

		// DISPLAY AREA
		JPanel doctorPanel = new JPanel(new BorderLayout());
		doctorPanel.setBackground(SURFACE_BG);
		doctorPanel.setBorder(createCardBorder("Currently Staffed Veternarians"));
		doctorArea = new JTextArea();
		doctorArea.setEditable(false);
		doctorArea.setLineWrap(true);
		doctorArea.setWrapStyleWord(true);
		styleTextArea(doctorArea, MONO_FONT);
		JScrollPane doctorScroll = new JScrollPane(doctorArea);
		doctorScroll.setBorder(BorderFactory.createLineBorder(BORDER_COLOR, 1));
		doctorPanel.add(doctorScroll, BorderLayout.CENTER);
		screen6.add(doctorPanel, BorderLayout.CENTER);


		// DOCTOR BUTTONS
		JButton backButtonP6 = new JButton("Back"); // Back button to return to the main menu
		JButton addDoctorButton = new JButton("Add Doctor");
		JButton removeDoctorButton = new JButton("Remove Doctor");

		styleSecondaryButton(backButtonP6, ACTION_BTN_FONT);
		styleSecondaryButton(addDoctorButton, ACTION_BTN_FONT);
		styleSecondaryButton(removeDoctorButton, ACTION_BTN_FONT);

		JPanel doctorButtonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 14, 4));
		doctorButtonPanel.setBackground(APP_BG);

		doctorButtonPanel.add(backButtonP6);
		doctorButtonPanel.add(addDoctorButton);
		doctorButtonPanel.add(removeDoctorButton);

		
		screen6.add(doctorButtonPanel, BorderLayout.SOUTH);

		// SCREEN 7: Patient Records (search appointments by owner and patient name)
		JPanel screen7 = new JPanel(new BorderLayout(15, 15));
		screen7.setBackground(APP_BG);
		screen7.setBorder(createScreenPadding());
		JLabel pageTitleP7 = new JLabel("Patient Records", SwingConstants.CENTER);
		stylePageTitle(pageTitleP7);
		screen7.add(pageTitleP7, BorderLayout.NORTH);

		// INPUT PANEL
		JPanel searchPanel = new JPanel(new GridLayout(1, 2, 16, 14));
		searchPanel.setBackground(SURFACE_BG);
		searchPanel.setBorder(createCardBorder("Search Patient"));

		// OWNER AND PATIENT FIELDS
		JPanel searchOwnerPanel = new JPanel(new BorderLayout(5, 5));
		searchOwnerPanel.setBackground(SURFACE_BG);
		JLabel searchOwnerLabel = new JLabel("Owner Name:");
		styleFieldLabel(searchOwnerLabel);
		searchOwnerPanel.add(searchOwnerLabel, BorderLayout.NORTH);
		searchOwnerName = new JTextField();
		styleTextField(searchOwnerName);
		searchOwnerPanel.add(searchOwnerName, BorderLayout.CENTER);

		JPanel searchPatientPanel = new JPanel(new BorderLayout(5, 5));
		searchPatientPanel.setBackground(SURFACE_BG);
		JLabel searchPatientLabel = new JLabel("Patient Name:");
		styleFieldLabel(searchPatientLabel);
		searchPatientPanel.add(searchPatientLabel, BorderLayout.NORTH);
		searchPatientName = new JTextField();
		styleTextField(searchPatientName);
		searchPatientPanel.add(searchPatientName, BorderLayout.CENTER);

		searchPanel.add(searchOwnerPanel);
		searchPanel.add(searchPatientPanel);

		// APPOINTMENT HISTORY DISPLAY
		JPanel historyPanel = new JPanel(new BorderLayout());
		historyPanel.setBackground(SURFACE_BG);
		historyPanel.setBorder(createCardBorder("Appointment History"));
		patientHistoryArea = new JTextArea();
		patientHistoryArea.setEditable(false);
		patientHistoryArea.setLineWrap(true);
		patientHistoryArea.setWrapStyleWord(true);
		styleTextArea(patientHistoryArea, MONO_FONT);
		JScrollPane historyScroll = new JScrollPane(patientHistoryArea);
		historyScroll.setBorder(BorderFactory.createLineBorder(BORDER_COLOR, 1));
		historyPanel.add(historyScroll, BorderLayout.CENTER);

		// CENTER PANEL
		JPanel searchCenterPanel = new JPanel(new BorderLayout(10, 16));
		searchCenterPanel.setBackground(APP_BG);
		searchCenterPanel.add(searchPanel, BorderLayout.NORTH);
		searchCenterPanel.add(historyPanel, BorderLayout.CENTER);
		screen7.add(searchCenterPanel, BorderLayout.CENTER);

		// SEARCH AND BACK BUTTONS
		JButton searchButton = new JButton("Search Records");
		stylePrimaryButton(searchButton, ACTION_BTN_FONT);
		JButton backButtonP7 = new JButton("Back");
		styleSecondaryButton(backButtonP7, ACTION_BTN_FONT);
		JPanel searchButtonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 14, 4));
		searchButtonPanel.setBackground(APP_BG);
		searchButtonPanel.add(backButtonP7);
		searchButtonPanel.add(searchButton);
		screen7.add(searchButtonPanel, BorderLayout.SOUTH); // searchButton still needs a listener that calls the backend search

		//<----------------------- SCREEN 8: Adding New Doctor  ----------------------->
		JPanel screen8 = new JPanel(new BorderLayout(15, 15));
		screen8.setBackground(APP_BG);
		screen8.setBorder(createScreenPadding());

		JLabel pageTitleP8 = new JLabel("Add Doctor", SwingConstants.CENTER);
		stylePageTitle(pageTitleP8);
		screen8.add(pageTitleP8, BorderLayout.NORTH);
		
		//DOCTOR INFORMATION
		JPanel addDoctorPanel = new JPanel(new GridLayout(4, 2, 15, 15));
		addDoctorPanel.setBackground(SURFACE_BG);
		addDoctorPanel.setBorder(createCardBorder("Doctor Information"));

		// Doctor Name
		JTextField doctorNameField = new JTextField();
		// Species Experience
		JList<Species> doctorSpeciesList =new JList<>(Species.values());
		// Handled Behaviors
		JList<Behavior> doctorBehaviorList =new JList<>(Behavior.values());
		// Availability
		JList<Availability> doctorAvailabilityList =new JList<>(Availability.values());
		// Qualifications
		JCheckBox doctorInsurance = new JCheckBox("Accepts Insurance");
		JCheckBox doctorSurgeon = new JCheckBox("Licensed Surgeon");
		JCheckBox doctorDentist = new JCheckBox("Licensed Dentist");
		styleCheckBox(doctorInsurance);
		styleCheckBox(doctorSurgeon);
		styleCheckBox(doctorDentist);
		
		//this is cool I learned you can actully allow multi select which works great for our enums! 
		//normally you need to hold ctrl but with this helper method you only have to click once to toggel!
		//MULTI SELECT BOXES
		enableMultiSelectOnClick(doctorSpeciesList);
		enableMultiSelectOnClick(doctorBehaviorList);
		enableMultiSelectOnClick(doctorAvailabilityList);
		
		//ADDING TO PANEL
		addDoctorPanel.add(new JLabel("Doctor Name:"));
		addDoctorPanel.add(doctorNameField);
		addDoctorPanel.add(new JLabel("Species Experience:"));
		addDoctorPanel.add(new JScrollPane(doctorSpeciesList));
		addDoctorPanel.add(new JLabel("Handled Behaviors:"));
		addDoctorPanel.add(new JScrollPane(doctorBehaviorList));
		addDoctorPanel.add(new JLabel("Availability:"));
		addDoctorPanel.add(new JScrollPane(doctorAvailabilityList));
		// QUALIFICATIONS: side-by-side checkboxes in their own card below the doctor info
		JPanel doctorQualificationsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 4));
		doctorQualificationsPanel.setBackground(SURFACE_BG);
		doctorQualificationsPanel.setBorder(createCardBorder("Qualifications"));
		doctorQualificationsPanel.add(doctorInsurance);
		doctorQualificationsPanel.add(doctorSurgeon);
		doctorQualificationsPanel.add(doctorDentist);

		// CENTER PANEL: doctor info on top, qualifications underneath
		JPanel addDoctorCenterPanel = new JPanel(new BorderLayout(10, 10));
		addDoctorCenterPanel.setBackground(APP_BG);
		// Hint so users know the three lists scroll and allow multiple selections.
		JLabel addDoctorHint = new JLabel(
			"Scroll and select for Species Experience, Handled Behaviors, and Availability.",
			SwingConstants.CENTER);
		styleFieldLabel(addDoctorHint);
		addDoctorCenterPanel.add(addDoctorHint, BorderLayout.NORTH);
		addDoctorCenterPanel.add(addDoctorPanel, BorderLayout.CENTER);
		addDoctorCenterPanel.add(doctorQualificationsPanel, BorderLayout.SOUTH);
		screen8.add(addDoctorCenterPanel, BorderLayout.CENTER);
		
		//CONFIRM AND BACK BUTTONS
		JButton confirmDoctorButton = new JButton("Confirm");
		JButton backButtonP8 = new JButton("Back");
		styleSecondaryButton(confirmDoctorButton, ACTION_BTN_FONT);
		styleSecondaryButton(backButtonP8, ACTION_BTN_FONT);
		JPanel addDoctorButtonPanel = new JPanel(
		new FlowLayout(FlowLayout.CENTER, 14, 4));
		addDoctorButtonPanel.setBackground(APP_BG);
		addDoctorButtonPanel.add(backButtonP8);
		addDoctorButtonPanel.add(confirmDoctorButton);
		screen8.add(addDoctorButtonPanel, BorderLayout.SOUTH);
		
		// SCREEN 9: Remove Doctor
		JPanel screen9 = new JPanel(new BorderLayout(15, 15));
		screen9.setBackground(APP_BG);
		screen9.setBorder(createScreenPadding());

		JLabel pageTitleP9 = new JLabel("Remove Doctor", SwingConstants.CENTER);
		stylePageTitle(pageTitleP9);
		screen9.add(pageTitleP9, BorderLayout.NORTH);
		
		// DOCTOR SELECTION
		JPanel removeDoctorPanel = new JPanel(new GridLayout(1, 2, 15, 15));
		removeDoctorPanel.setBackground(SURFACE_BG);
		removeDoctorPanel.setBorder(createCardBorder("Doctor Selection"));
		JComboBox<String> removeDoctorBox = new JComboBox<>();
		removeDoctorPanel.add(new JLabel("Select Doctor:"));
		removeDoctorPanel.add(removeDoctorBox);
		
		screen9.add(removeDoctorPanel, BorderLayout.NORTH);
		
		//REMOVE DOCTOR BUTTONS
		JButton confirmRemoveDoctorButton = new JButton("Remove Doctor");
		JButton backButtonP9 = new JButton("Back");
		styleSecondaryButton(confirmRemoveDoctorButton, ACTION_BTN_FONT);
		styleSecondaryButton(backButtonP9, ACTION_BTN_FONT);

		JPanel removeDoctorButtonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 14, 4));
		removeDoctorButtonPanel.setBackground(APP_BG);
		removeDoctorButtonPanel.add(backButtonP9);
		removeDoctorButtonPanel.add(confirmRemoveDoctorButton);

		screen9.add(removeDoctorButtonPanel, BorderLayout.SOUTH);

		// Keep the title above the selection panel
		JPanel removeDoctorTop = new JPanel(new BorderLayout(15, 15));
		removeDoctorTop.setBackground(APP_BG);
		removeDoctorTop.add(pageTitleP9, BorderLayout.NORTH);
		removeDoctorTop.add(removeDoctorPanel, BorderLayout.CENTER);

		screen9.add(removeDoctorTop, BorderLayout.NORTH);
		
		//SCREEN 10 Process Patients
		JPanel screen10 = new JPanel(new BorderLayout(15, 15));
		screen10.setBackground(APP_BG);
		screen10.setBorder(createScreenPadding());
		JLabel pageTitleP10 = new JLabel("Process Patient", SwingConstants.CENTER);
		stylePageTitle(pageTitleP10);
		screen10.add(pageTitleP10, BorderLayout.NORTH);
		
		// NEXT PATIENT DISPLAY
		JPanel processPatientPanel = new JPanel(new BorderLayout());
		processPatientPanel.setBackground(SURFACE_BG);
		processPatientPanel.setBorder(createCardBorder("Next Patient in Queue"));

		JTextArea processPatientArea = new JTextArea();
		processPatientArea.setEditable(false);
		processPatientArea.setLineWrap(true);
		processPatientArea.setWrapStyleWord(true);
		styleTextArea(processPatientArea, MONO_FONT);
		JScrollPane processPatientScroll =new JScrollPane(processPatientArea);

		processPatientPanel.add(processPatientScroll, BorderLayout.CENTER);
		
		// COMPATIBLE DOCTORS
		JPanel compatibleDoctorPanel = new JPanel(new GridLayout(2, 1, 10, 10));
		compatibleDoctorPanel.setBackground(SURFACE_BG);
		compatibleDoctorPanel.setBorder(createCardBorder("Compatible Doctors"));
		JButton findDoctorsButton = new JButton("Find Compatible Doctors");
		styleSecondaryButton(findDoctorsButton, ACTION_BTN_FONT);
		JComboBox<String> compatibleDoctorBox = new JComboBox<>();
		styleComboBox(compatibleDoctorBox);

		compatibleDoctorPanel.add(findDoctorsButton);
		compatibleDoctorPanel.add(compatibleDoctorBox);
		
		// CENTER PANEL
		JPanel processCenterPanel = new JPanel(new BorderLayout(10, 16));
		processCenterPanel.setBackground(APP_BG);
		processCenterPanel.add(processPatientPanel, BorderLayout.CENTER);
		processCenterPanel.add(compatibleDoctorPanel, BorderLayout.SOUTH);

		screen10.add(processCenterPanel, BorderLayout.CENTER);
		
		// PROCESS AND BACK BUTTONS
		JButton processPatientButton = new JButton("Process Patient");
		JButton backButtonP10 = new JButton("Back");

		stylePrimaryButton(processPatientButton, ACTION_BTN_FONT);
		styleSecondaryButton(backButtonP10, ACTION_BTN_FONT);
		JPanel processButtonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 14, 4));
		processButtonPanel.setBackground(APP_BG);
		processButtonPanel.add(backButtonP10);
		processButtonPanel.add(processPatientButton);
		screen10.add(processButtonPanel, BorderLayout.SOUTH);
		//leave false so that you cant just select a patient without a doctor
		processPatientButton.setEnabled(false);
		
		// ACTIONLISTENER SECTION
		P1B1.addActionListener(e -> cardLayout.show(mainPanel, "Screen2"));
		P1B3.addActionListener(e -> {refreshDoctorRecords();cardLayout.show(mainPanel, "Screen6");});
		backButtonP6.addActionListener(e -> cardLayout.show(mainPanel, "Screen1"));
		P1B4.addActionListener(e -> {// Start each visit with a blank search.
			searchOwnerName.setText("");
			searchPatientName.setText("");
			patientHistoryArea.setText("");
			cardLayout.show(mainPanel, "Screen7");});
		backButtonP7.addActionListener(e -> cardLayout.show(mainPanel, "Screen1"));
		P2B1.addActionListener(e -> cardLayout.show(mainPanel, "Screen3"));
		P2B2.addActionListener(e -> {
			clearRemovePatientFields();
			cardLayout.show(mainPanel, "Screen4");
		});
		FindButton.addActionListener(e -> findPatient());
		P2B3.addActionListener(e -> {refreshRegisteredAppointments();cardLayout.show(mainPanel, "Screen5");});
		P2B4.addActionListener(e -> cardLayout.show(mainPanel, "Screen1"));
		backButtonP5.addActionListener(e -> cardLayout.show(mainPanel, "Screen2"));
		backButtonP3.addActionListener(e -> cardLayout.show(mainPanel, "Screen2"));
		backButtonP4.addActionListener(e -> cardLayout.show(mainPanel, "Screen2"));
		confirmButton.addActionListener(e -> {// Only leave the form if the patient was actually added.
			if (addPatientFromForm()) 
			{
				cardLayout.show(mainPanel, "Screen1");
			}
		});
		
		addDoctorButton.addActionListener(e -> {cardLayout.show(mainPanel, "Screen8");});
		backButtonP8.addActionListener(e -> {cardLayout.show(mainPanel, "Screen6");});
		
		//this is to make sure all the selected items are actully allowed or that you didnt forget to select a speiceis when adding a doctor
		confirmDoctorButton.addActionListener(e -> {
		    try
		    {
		        String name = doctorNameField.getText().trim();
		        Set<Species> species = new HashSet<>(doctorSpeciesList.getSelectedValuesList());
		        Set<Behavior> behaviors = new HashSet<>(doctorBehaviorList.getSelectedValuesList());
		        Set<Availability> days = new HashSet<>(doctorAvailabilityList.getSelectedValuesList());
		        boolean insurance = doctorInsurance.isSelected();
		        boolean surgeon = doctorSurgeon.isSelected();
		        boolean dentist = doctorDentist.isSelected();
		        Doctor_Info newDoctor = new Doctor_Info(name,species,behaviors,days,insurance,surgeon,dentist,0);
		        backend.addDoctor(newDoctor);
		        JOptionPane.showMessageDialog(screen8,"Doctor successfully added!");
		        
		        // Clear the input fields
		        doctorNameField.setText("");
		        doctorSpeciesList.clearSelection();
		        doctorBehaviorList.clearSelection();
		        doctorAvailabilityList.clearSelection();
		        doctorInsurance.setSelected(false);
		        doctorSurgeon.setSelected(false);
		        doctorDentist.setSelected(false);
		        // Return to Manage Doctors
		        cardLayout.show(mainPanel, "Screen1");
		    }
		    catch (IllegalArgumentException ex)
		    {
		        JOptionPane.showMessageDialog(screen8,ex.getMessage(),"Invalid Information",JOptionPane.ERROR_MESSAGE);
		    } 
		    catch (FileNotFoundException ex)
		    {
		        JOptionPane.showMessageDialog(screen8,"Error saving doctor to file.","File Error",JOptionPane.ERROR_MESSAGE);
		    }
		    
		});
		
		backButtonP9.addActionListener(e -> {cardLayout.show(mainPanel, "Screen6");});
		
		//this adds the doctors to the box when the screen moves so that way its able to update with new doctors
		removeDoctorButton.addActionListener(e -> 
		{
			removeDoctorBox.removeAllItems();
		    for (int i = 0; i < backend.getDoctorRecords().size(); i++)
		    {
		        Doctor_Info doctor = backend.getDoctorRecords().get(i);
		        removeDoctorBox.addItem(doctor.getDoctorName());
		    }
		    cardLayout.show(mainPanel, "Screen9");
		});
		
		// Confirm removal
		confirmRemoveDoctorButton.addActionListener(e -> {
		    String selectedDoctor = (String) removeDoctorBox.getSelectedItem();
		    
		    // Check if a doctor is selected
		    if (selectedDoctor == null)
		    {
		        JOptionPane.showMessageDialog(screen9,
		            "Please select a doctor.");
		        return;
		    }

		    // Confirm removal
		    int choice = JOptionPane.showConfirmDialog(
		        screen9,
		        "Are you sure you want to remove " + selectedDoctor + "?",
		        "Confirm Removal",
		        JOptionPane.YES_NO_OPTION
		    );
		    if (choice != JOptionPane.YES_OPTION)
		    {
		        return;
		    }
		    try
		    {
		        boolean removed = backend.removeDoctor(selectedDoctor);
		        if (removed)
		        {
		            JOptionPane.showMessageDialog(screen9,"Doctor successfully removed!");
		            // Refresh doctor display
		            doctorArea.setText("");
		            for (int i = 0; i < backend.getDoctorRecords().size(); i++)
		            {
		                doctorArea.append(backend.getDoctorRecords().get(i).toString()+ "\n\n");
		            }
		            cardLayout.show(mainPanel, "Screen6");
		        }
		        else
		        {
		            JOptionPane.showMessageDialog(screen9,
		                "Doctor not found.");
		        }
		    }
		    catch (FileNotFoundException ex)
		    {
		        JOptionPane.showMessageDialog(screen9,
		            "Error saving doctor records.",
		            "File Error",
		            JOptionPane.ERROR_MESSAGE);
		    }
		});
		
		P1B2.addActionListener(e -> {
			Patient_Info patient = backend.getNextPatient();
			if(patient == null)
			{
				JOptionPane.showMessageDialog(screen10, "No patients in the queue.");
				return;
			}
			processPatientArea.setText(patient.toString());
			compatibleDoctorBox.removeAllItems();
			processPatientButton.setEnabled(false);
			cardLayout.show(mainPanel, "Screen10");});
		//find the best doctors for the patients
		findDoctorsButton.addActionListener(e -> {
			compatibleDoctorBox.removeAllItems();
		    
			 GenLL<Doctor_Info> doctors = backend.getCompatibleDoctors();
			 for (int i = 0; i < doctors.size(); i++)
			 {
			     compatibleDoctorBox.addItem(
			         doctors.get(i).getDoctorName());
			 }
			 if (doctors.size() > 0)
			    {
			        processPatientButton.setEnabled(true);
			    }
			    else
			    {
			        processPatientButton.setEnabled(false);
			    }
		});
		//processes and removes the first in the FIFO
		processPatientButton.addActionListener(e -> {

		    String selectedDoctor =
		        (String) compatibleDoctorBox.getSelectedItem();

		    try
		    {
		        Patient_Info processedPatient =
		            backend.assignNextPatient(selectedDoctor);

		        if (processedPatient == null)
		        {
		            JOptionPane.showMessageDialog(screen10,
		                "Unable to process patient.");
		            return;
		        }

		        JOptionPane.showMessageDialog(screen10,"Patient successfully processed!");
		        compatibleDoctorBox.removeAllItems();
		        processPatientButton.setEnabled(false);

		        Patient_Info nextPatient = backend.getNextPatient();

		        if (nextPatient == null)
		        {
		            processPatientArea.setText("No patients the in queue.");
		        }
		        else
		        {
		            processPatientArea.setText(nextPatient.toString());
		        }
		    }
		    catch (FileNotFoundException ex)
		    {
		        JOptionPane.showMessageDialog(screen10,
		            "Error saving doctor records.");
		    }
		});
		backButtonP10.addActionListener(e -> {cardLayout.show(mainPanel, "Screen1");});
		
		//finds the patients records and displays all
		searchButton.addActionListener(e -> {
			String owner = searchOwnerName.getText().trim();
			String patient = searchPatientName.getText().trim();
			
			if (owner.isEmpty() || patient.isEmpty())
			{
			    JOptionPane.showMessageDialog(screen7,
			        "Please enter both names.");
			    return;
			}
			GenLL<Patient_Info> records = backend.getAppointmentRecords();
			patientHistoryArea.setText("");
			int foundCount = 0;

			for (int i = 0; i < records.size(); i++)
			{
			    Patient_Info record = records.get(i);
			    if (record.getOwnerName().equalsIgnoreCase(owner)
			    	    && record.getPatientName().equalsIgnoreCase(patient))
			    	{
			    		foundCount++;
			    		patientHistoryArea.append("Appointment #" + foundCount + "\n");
			    		patientHistoryArea.append(record.toString() + "\n\n");
			    	}
			}
			if (foundCount == 0)
		    {
		        patientHistoryArea.setText("Patient not found.");
		    }
		    patientHistoryArea.setCaretPosition(0);
		});

		

		// Adds the screens to the mainPanel so if you need to add more menus put them here.
		mainPanel.add(screen1, "Screen1");
		mainPanel.add(screen2, "Screen2");
		mainPanel.add(screen3, "Screen3");
		mainPanel.add(screen4, "Screen4");
		mainPanel.add(screen5, "Screen5");
		mainPanel.add(screen6, "Screen6");
		mainPanel.add(screen7, "Screen7");
		mainPanel.add(screen8, "Screen8");
		mainPanel.add(screen9, "Screen9");
		mainPanel.add(screen10, "Screen10");

		// These dont need to be tuched just a closing and opening of the panel.
		frame.add(mainPanel);
		frame.setVisible(true);
	}

	private static void applyLookAndFeel() {
		try {
			for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
				if ("Nimbus".equals(info.getName())) {
					UIManager.setLookAndFeel(info.getClassName());
					return;
				}
			}
			UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
		} catch (Exception ignored) {
			// Fall back to default Swing L&F if unavailable
		}
	}

	private static Border createCardBorder(String title) {
		Border line = BorderFactory.createLineBorder(BORDER_COLOR, 1, true);
		Border padding = BorderFactory.createEmptyBorder(12, 14, 12, 14);
		TitledBorder titled = BorderFactory.createTitledBorder(
				line,
				title,
				TitledBorder.LEFT,
				TitledBorder.TOP,
				LABEL_FONT,
				TEXT_PRIMARY
		);
		return BorderFactory.createCompoundBorder(titled, padding);
	}

	private static Border createScreenPadding() {
		return BorderFactory.createEmptyBorder(22, 28, 22, 28);
	}

	private static void styleSidebar(JPanel sidebar, JLabel brandLabel, JLabel subtitleLabel) {
		sidebar.setBackground(SIDEBAR_BG);
		sidebar.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 3, SIDEBAR_ACCENT));

		brandLabel.setFont(LOGO_FONT);
		brandLabel.setForeground(Color.WHITE);

		subtitleLabel.setFont(LABEL_FONT);
		subtitleLabel.setForeground(SIDEBAR_ACCENT);
	}

	private static void stylePageTitle(JLabel titleLabel) {
		titleLabel.setFont(TITLE_FONT);
		titleLabel.setForeground(TEXT_PRIMARY);
	}

	private static void styleFieldLabel(JLabel label) {
		label.setFont(LABEL_FONT);
		label.setForeground(TEXT_PRIMARY);
	}

	private static void styleTextField(JTextField field) {
		field.setFont(INPUT_FONT);
		field.setForeground(TEXT_PRIMARY);
		field.setBackground(SURFACE_BG);
		field.setCaretColor(TEXT_PRIMARY);
		field.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createLineBorder(BORDER_COLOR, 1),
				BorderFactory.createEmptyBorder(6, 10, 6, 10)
		));
	}

	private static <E> void styleComboBox(JComboBox<E> comboBox) {
		comboBox.setFont(INPUT_FONT);
		comboBox.setForeground(TEXT_PRIMARY);
		comboBox.setBackground(SURFACE_BG);
	}

	private static void styleCheckBox(JCheckBox checkBox) {
		checkBox.setFont(INPUT_FONT);
		checkBox.setForeground(TEXT_PRIMARY);
		checkBox.setBackground(SURFACE_BG);
		checkBox.setFocusPainted(false);
	}

	private static void styleTextArea(JTextArea area, Font font) {
		area.setFont(font);
		area.setForeground(TEXT_PRIMARY);
		area.setBackground(SURFACE_BG);
		area.setCaretColor(TEXT_PRIMARY);
		area.setMargin(new Insets(10, 12, 10, 12));
	}

	private static void stylePrimaryButton(JButton button, Font font) {
		styleSecondaryButton(button, font);
	}

	private static void styleSecondaryButton(JButton button, Font font) {
		button.setFont(font);
		button.setBackground(SECONDARY_BTN);
		button.setForeground(TEXT_PRIMARY);
		button.setOpaque(true);
		button.setContentAreaFilled(true);
		button.setFocusPainted(false);
		button.setCursor(new Cursor(Cursor.HAND_CURSOR));
		button.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createLineBorder(BORDER_COLOR, 1),
				BorderFactory.createEmptyBorder(10, 18, 10, 18)
		));
	}

	// Reads the New Patient form and sends it to the backend.
	// Returns true if the patient was added, false if the input was rejected.
	private static boolean addPatientFromForm() {
		// A new Set is made on every click, so each appointment gets its own.
		Set<Availability> selectedDays = new HashSet<>();
		selectedDays.add((Availability) availabilitybox.getSelectedItem());

		try {
			backend.addPatient(
					ownerName.getText().trim(),
					patientName.getText().trim(),
					insurance.isSelected(),
					(Species) speciesbox.getSelectedItem(),
					(Behavior) behaviorbox.getSelectedItem(),
					vaccinated.isSelected(),
					(reasonForVisit) reasonForVisitbox.getSelectedItem(),
					emergency.isSelected(),
					selectedDays);
		} catch (IllegalArgumentException ex) {
			// Patient_Info's setters throw this for blank names or missing selections.
			JOptionPane.showMessageDialog(null, ex.getMessage(), "Invalid Input", JOptionPane.ERROR_MESSAGE);
			return false;
		} catch (FileNotFoundException ex) {
			// The appointment was still added to the queue and records; only the file save failed.
			JOptionPane.showMessageDialog(null,
				"Appointment added for " + patientName.getText().trim() + ", but the file could not be saved.");
			clearNewPatientForm();
			return true;
		}

		JOptionPane.showMessageDialog(null, "Appointment added for " + patientName.getText().trim() + ".");
		clearNewPatientForm();
		return true;
	}
	
	// Reads the patient and owner name and searches for it
	// Returns false if incorrect input or no matches found
	// Returns true if match is found and prompts the user to either delete the appointment thats previewed or cancel operation
	private static boolean findPatient() {
		String owner = removeOwnerName.getText().trim();
		String patient = removePatientName.getText().trim();

		if (owner.isEmpty() || patient.isEmpty()) {
			foundPatientArea.setText("Please enter both an owner name and a patient name.");
		    return false;
		}
		
		Patient_Info match = backend.findFirstMatch(owner, patient);
		if (match == null) {
			foundPatientArea.setText("No appointment matches found");
		    return false;
		}
		
		foundPatientArea.setText(match.toString());
		
		int choice = JOptionPane.showConfirmDialog(
	            null,
	            "Do you want to delete this appointment?",
	            "Confirm Deletion",
	            JOptionPane.YES_NO_OPTION
	    );
		
		if (choice == JOptionPane.YES_OPTION) {
			try {
				boolean removed = backend.removeFirstMatch(owner, patient);
		        if (removed) {
		        	JOptionPane.showMessageDialog(null, "Appointment removed for " + patient + ".");
		            clearRemovePatientFields();
		        } else {
		        	JOptionPane.showMessageDialog(null, "Could not remove the appointment.");
		        }
			} catch (FileNotFoundException ex) {
				// The appointment was removed from the queue; only saving queue.txt failed.
				JOptionPane.showMessageDialog(null,
					"Appointment removed for " + patient + ", but the queue file could not be saved.");
				clearRemovePatientFields();
			}
		}
		
		return true;
	}
	
	// Resets the remove patient page so that it starts blank when opened
	private static void clearRemovePatientFields() {
		removeOwnerName.setText("");
        removePatientName.setText("");
        foundPatientArea.setText("");
	}

	// Resets the New Patient form so the next entry starts blank.
	private static void clearNewPatientForm() {
		ownerName.setText("");
		patientName.setText("");
		speciesbox.setSelectedIndex(0);
		behaviorbox.setSelectedIndex(0);
		reasonForVisitbox.setSelectedIndex(0);
		availabilitybox.setSelectedIndex(0);
		insurance.setSelected(false);
		vaccinated.setSelected(false);
		emergency.setSelected(false);
	}

	// Fills the Registered screen's display area with every stored appointment.
	private static void refreshRegisteredAppointments() {
		GenLL<Patient_Info> records = backend.getAppointmentQueueRecords(); // Gets the CURRENT queue, which is displayed in 'Current Appointments'.

		if (records.size() == 0) {
			registeredArea.setText("No appointments are currently registered.");
			return;
		}

		// Clear the old list, then add each appointment using Patient_Info's toString().
		registeredArea.setText("");
		for (int i = 0; i < records.size(); i++) {
			registeredArea.append("Appointment #" + (i + 1) + "\n");
			registeredArea.append(records.get(i).toString() + "\n\n");
		}
		registeredArea.setCaretPosition(0);

	}

	// Fills the Veternarian Records screen with every doctor loaded from doctors.txt.
	private static void refreshDoctorRecords() {
		GenLL<Doctor_Info> doctors = backend.getDoctorRecords();

		if (doctors.size() == 0) {
			doctorArea.setText("No veternarians are currently on staff.");
			return;
		}

		// Clear the old list, then add each doctor using Doctor_Info's toString().
		doctorArea.setText("");
		for (int i = 0; i < doctors.size(); i++) {
			doctorArea.append("Veternarian #" + (i + 1) + "\n");
			doctorArea.append(doctors.get(i).toString() + "\n\n");
		}
		doctorArea.setCaretPosition(0);
	}

  // enableMultiSelectOnClick(): Lets a JList toggle items on a single click
  // (no need to hold Ctrl to select multiple).
  private static void enableMultiSelectOnClick(JList<?> list)
  {
    list.setSelectionModel(new DefaultListSelectionModel()
    {
      @Override
      public void setSelectionInterval(int index0, int index1)
      {
        if (isSelectedIndex(index0))
        {
          removeSelectionInterval(index0, index1);
        }
        else
        {
          addSelectionInterval(index0, index1);
        }
      }
    });

    list.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
  }
}
