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
	
	// findFirsMatch(): Finds a specific patient and returns the first instance it if found
	public Patient_Info findFirstMatch(String ownerName, String patientName) {
	    return appointmentQueue.findFirstMatch(ownerName, patientName);
	}
	
	// removeFirstMatch(): Removes a specific appointment using patient name and owner name from queue starting from the head
	public boolean removeFirstMatch(String ownerName, String patientName) {
	    Patient_Info match = appointmentQueue.findFirstMatch(ownerName, patientName);
	    boolean removed = appointmentQueue.removeFirstMatch(ownerName, patientName);

	    if (removed && match != null && patientRecords != null) {
	        patientRecords.remove(match);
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
	
	// findAppointments() searches through appointment queue and 
}
