import java.io.FileNotFoundException;
import java.util.Set;

public class Veternarian_Aid_BE {
	// Initializes a new record for patients.
	private GenLL<Patient_Info> patientRecords;
	private AppointmentQueue appointmentQueue;
	private GenLL<Doctor_Info> doctorRecords;

	public Veternarian_Aid_BE()
	{
		patientRecords = new GenLL<>();
		appointmentQueue = new AppointmentQueue();
		
	    try 
	    {
	        doctorRecords = DoctorFileHandler.loadDoctors();
	    } catch (FileNotFoundException e) {
	        System.out.println("Error loading doctors.");
	        doctorRecords = new GenLL<>();
	    }
	}
	
	// Returns all stored patient records.
	public GenLL<Patient_Info> getPatientRecords()
	{
		return patientRecords;
	}

	//Checks for insurance
	public boolean insuranceCheck(boolean insurance)
	{
		return insurance;
	}

	//addPatient(): Adds a patient's appointment to queue and stores the info to the patient's records.
	public void addPatient(String newOwnerName,String newPatientName, boolean anInsurance,
			Species newSpecies,Behavior newBehavior,boolean isVaccinated, 
			reasonForVisit newReason,boolean isEmergency, Set<Availability> anAvailability)
	{
		Patient_Info newPatient = new Patient_Info(newOwnerName, newPatientName, anInsurance, newSpecies,
			newBehavior, isVaccinated, newReason, isEmergency, anAvailability);
			
		// Patient information goes into both structures (LL and queue), so removing it from the queue later does not erase it from the patient's records.

		appointmentQueue.addToQueue(newPatient); // Adds to today's appointment queue.
		patientRecords.add(newPatient);          // Saves every appointment, so repeat visits build a history.
	}
	
	// viewCurrentAppointments(): View all appointments for the day.
  	public void viewCurrentAppointments()
	{
		appointmentQueue.displayAppointments();
	}
	
	// removeAppointment(): Removes the next appointment in line from the queue.
	public Patient_Info removeNextAppointment()
	{
		return appointmentQueue.removeFromQueue();
	}

	// searchPatientRecords(): Searches for all the appointments associated with a owner and patient's name, and stores them in a GenLL.
	// This will then be called by the front-end to display the patient's appointment records.
	public GenLL<Patient_Info> searchPatientRecords(String aOwnerName, String aPatientName)
	{
		GenLL<Patient_Info> recordsForPatient = new GenLL<>(); // Initializes a new LL, which will store the appointments/history associated with an owner and patient name.

		// Calls trim() method to make sure any whitespace from input is removed.
		String ownerName = aOwnerName.trim();
		String patientName = aPatientName.trim();

		for (int i = 0; i < patientRecords.size(); i++) // Iterate through the current patient records and search for appointments associated with the given info.
		{
			Patient_Info patientInfo = patientRecords.get(i);

			if (patientInfo.getOwnerName().equalsIgnoreCase(ownerName) && patientInfo.getPatientName().equalsIgnoreCase(patientName))
			{
				recordsForPatient.add(patientInfo);
			}
		}
		
		return recordsForPatient;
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
	
	
}
