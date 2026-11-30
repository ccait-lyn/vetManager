import java.io.FileNotFoundException;
import java.util.Set;

public class Veternarian_Aid_BE {
	// Stores every appointment ever made (one Patient_Info per visit).
	private GenLL<Patient_Info> appointmentRecords;
	private AppointmentQueue appointmentQueue;
	private GenLL<Doctor_Info> doctorRecords;

	// File names: patients.txt is the permanent history log, queue.txt is the current appointment queue.
	private static final String RECORDS_FILE = "patients.txt";
	private static final String QUEUE_FILE = "queue.txt";

	public Veternarian_Aid_BE()
	{
		try 
		{
			appointmentRecords = PatientFileHandler.loadPatients(RECORDS_FILE);
		} 
		catch (FileNotFoundException e) 
		{
			System.out.println("Could not load patient records.");
			appointmentRecords = new GenLL<>(); 
		}
		catch (IllegalArgumentException e) {
    		throw new IllegalStateException("Patient records are corrupted.", e);
		}
		
		appointmentQueue = new AppointmentQueue();

		// Rebuild the queue from queue.txt so the current queue is restored in the same order it was saved.
		try
		{
			GenLL<Patient_Info> savedQueue = PatientFileHandler.loadPatients(QUEUE_FILE);
			for (int i = 0; i < savedQueue.size(); i++)
			{
				appointmentQueue.addToQueue(savedQueue.get(i));
			}
		}
		catch (FileNotFoundException e)
		{
			// No queue.txt yet (first run), so start with an empty queue.
			System.out.println("No saved appointment queue found. Starting with an empty queue.");
		}
		catch (IllegalArgumentException e) {
    		throw new IllegalStateException("Appointment queue file is corrupted.", e);
		}

	    try 
	    {
	        doctorRecords = DoctorFileHandler.loadDoctors();
	    } catch (FileNotFoundException e) {
	        System.out.println("Error loading doctors.");
	        doctorRecords = new GenLL<>();
	    }
		catch (IllegalArgumentException e) {
    		throw new IllegalStateException("Doctor records are corrupted.", e);
		}
	}
	
	// Returns every stored appointment.
	public GenLL<Patient_Info> getAppointmentRecords()
	{
		return appointmentRecords;
	}

	//Checks for insurance
	public boolean insuranceCheck(boolean insurance)
	{
		return insurance;
	}

	//addPatient(): Adds a patient's appointment to queue and stores the info to the patient's records.
	public void addPatient(String newOwnerName,String newPatientName, boolean anInsurance,
			Species newSpecies,Behavior newBehavior,boolean isVaccinated, 
			reasonForVisit newReason,boolean isEmergency, Set<Availability> anAvailability) throws FileNotFoundException
	{
		Patient_Info newPatient = new Patient_Info(newOwnerName, newPatientName, anInsurance, newSpecies,
			newBehavior, isVaccinated, newReason, isEmergency, anAvailability);
			
		// Patient information goes into both structures (LL and queue), so removing it from the queue later does not erase it from the patient's records.

		appointmentQueue.addToQueue(newPatient); // Adds to today's appointment queue.
		appointmentRecords.add(newPatient);         // Saves every appointment, so repeat visits build a history.
		PatientFileHandler.savePatients(appointmentRecords, RECORDS_FILE); // saves to patient records to file
		saveQueue(); // saves the current queue to its own file
	}
	
	// viewCurrentAppointments(): View all appointments for the day.
  	public void viewCurrentAppointments()
	{
		appointmentQueue.displayAppointments();
	}

	// saveQueue(): Saves the current appointment queue (head to tail) to queue.txt.
	private void saveQueue() throws FileNotFoundException
	{
		PatientFileHandler.savePatients(appointmentQueue.toGenLL(), QUEUE_FILE);
	}
	// searchPatientRecords(): Searches for all the appointments associated with a owner and patient's name, and stores them in a GenLL.
	// This will then be called by the front-end to display the patient's appointment records.
	public GenLL<Patient_Info> searchPatientRecords(String aOwnerName, String aPatientName)
	{
		GenLL<Patient_Info> recordsForPatient = new GenLL<>(); // Initializes a new LL, which will store the appointments/history associated with an owner and patient name.

		// Calls trim() method to make sure any whitespace from input is removed.
		String ownerName = aOwnerName.trim();
		String patientName = aPatientName.trim();

		for (int i = 0; i < appointmentRecords.size(); i++) // Iterate through the current patient records and search for appointments associated with the given info.
		{
			Patient_Info patientInfo = appointmentRecords.get(i);

			if (patientInfo.getOwnerName().equalsIgnoreCase(ownerName) && patientInfo.getPatientName().equalsIgnoreCase(patientName))
			{
				recordsForPatient.add(patientInfo);
			}
		}
		
		return recordsForPatient;
	}
	
	// findFirsMatch(): Finds a specific patient and returns the first instance it if found
	public Patient_Info findFirstMatch(String ownerName, String patientName) {
	    return appointmentQueue.findFirstMatch(ownerName, patientName);
	}
	
	// removeFirstMatch(): Removes a specific appointment using patient name and owner name from queue starting from the head.
	// Patient records are NOT changed, so the appointment stays in the patient's history.
	public boolean removeFirstMatch(String ownerName, String patientName) throws FileNotFoundException {
	    boolean removed = appointmentQueue.removeFirstMatch(ownerName, patientName);

	    if (removed) {
	        saveQueue();
	    }

	    return removed;
	}
	
	// Gets the genLL from AppointmentQueue
	public GenLL<Patient_Info> getAppointmentQueueRecords() {
	    if (appointmentQueue == null) {
	        return new GenLL<>();
	    }
	    return appointmentQueue.toGenLL();
	}

	// DOCTOR FILE AND LIST HANDLING
	
	public void saveDoctorRecords() throws FileNotFoundException 
	{
	    DoctorFileHandler.saveDoctors(doctorRecords);
	}

	public GenLL<Doctor_Info> getDoctorRecords()
	{
		return doctorRecords;
	}
	
	public void addDoctor(Doctor_Info doctor) throws FileNotFoundException 
	{
	    doctorRecords.add(doctor);
	    saveDoctorRecords();
	}
	
	public boolean removeDoctor(String doctorName) throws FileNotFoundException {

	    for (int i = 0; i < doctorRecords.size(); i++) {

	        Doctor_Info doctor = doctorRecords.get(i);

	        if (doctor.getDoctorName().equalsIgnoreCase(doctorName)) {

	            doctorRecords.remove(doctor);
	            DoctorFileHandler.saveDoctors(doctorRecords);
	            return true;
	        }
	    }

	    return false;
	}

	// PROCESSING PATIENTS

	// assignNextPatient(): Assigns the patient at the front of the queue to the named doctor,
	// if that doctor can treat them. Removes the patient from the queue and saves.
	public Patient_Info assignNextPatient(String doctorName) throws FileNotFoundException {
	    Patient_Info patient = appointmentQueue.headInfo();
	    if (patient == null) {
	        return null;
	    }

	    for (int i = 0; i < doctorRecords.size(); i++)
	    {
	        Doctor_Info doctor = doctorRecords.get(i);
	        if (doctor.getDoctorName().equalsIgnoreCase(doctorName)) {

	            if (doctor.canTreatPatient(patient))
	            {
	                appointmentQueue.removeFromQueue();
	                saveQueue(); // keep queue.txt in sync so processed patients don't come back
	                doctor.incrementPatientsHelped();
	                saveDoctorRecords();
	                return patient;
	            }

	            return null;
	        }
	    }

	    return null;
	}

	// getNextPatient(): Returns the patient at the front of the queue without removing them.
	public Patient_Info getNextPatient()
	{
	    return appointmentQueue.headInfo();
	}

	// getCompatibleDoctors(): Returns a list of doctors who can treat the next patient in the queue.
	public GenLL<Doctor_Info> getCompatibleDoctors()
	{
	    GenLL<Doctor_Info> compatibleDoctors = new GenLL<>();

	    Patient_Info patient = getNextPatient();

	    if (patient == null)
	    {
	        return compatibleDoctors;
	    }

	    for (int i = 0; i < doctorRecords.size(); i++)
	    {
	        Doctor_Info doctor = doctorRecords.get(i);

	        if (doctor.canTreatPatient(patient))
	        {
	            compatibleDoctors.add(doctor);
	        }
	    }

	    return compatibleDoctors;
	}
}
