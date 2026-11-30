import java.io.FileNotFoundException;
import java.util.Set;

public class Veternarian_Aid_BE {
	// Stores every appointment ever made (one Patient_Info per visit).
	private GenLL<Patient_Info> appointmentRecords;
	private AppointmentQueue appointmentQueue;
	private GenLL<Doctor_Info> doctorRecords;

	public Veternarian_Aid_BE()
	{
		appointmentRecords = new GenLL<>();
		appointmentQueue = new AppointmentQueue();
		
	    try 
	    {
	        doctorRecords = DoctorFileHandler.loadDoctors();
	    } catch (FileNotFoundException e) {
	        System.out.println("Error loading doctors.");
	        doctorRecords = new GenLL<>();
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
			reasonForVisit newReason,boolean isEmergency, Set<Availability> anAvailability)
	{
		Patient_Info newPatient = new Patient_Info(newOwnerName, newPatientName, anInsurance, newSpecies,
			newBehavior, isVaccinated, newReason, isEmergency, anAvailability);
			
		// Patient information goes into both structures (LL and queue), so removing it from the queue later does not erase it from the patient's records.

		appointmentQueue.addToQueue(newPatient); // Adds to today's appointment queue.
		appointmentRecords.add(newPatient);          // Saves every appointment, so repeat visits build a history.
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
	    // Searches all historical appointments for a patient.
    public GenLL<Patient_Info> searchPatientHistory(
            String owner, String patient) {

        validateSearchNames(owner, patient);

        GenLL<Patient_Info> results = new GenLL<>();

        for (int i = 0; i < appointmentRecords.size(); i++) {
            Patient_Info record = appointmentRecords.get(i);

            if (record.getOwnerName().equalsIgnoreCase(owner.trim())
                    && record.getPatientName().equalsIgnoreCase(patient.trim())) {
                results.add(record);
            }
        }

        return results;
    }

    // Returns the current appointment queue.
    public GenLL<Patient_Info> getActiveAppointments() {
        return appointmentQueue.getActiveAppointments();
    }

    // Finds a patient's active appointment.
    public Patient_Info findAppointment(String owner, String patient) {
        validateSearchNames(owner, patient);

        return appointmentQueue.findAppointment(
                owner.trim(), patient.trim());
    }

    // Cancels an active appointment.
    public boolean cancelAppointment(Patient_Info appointment) {
        return appointmentQueue.cancelAppointment(appointment);
    }

    // Validates patient search information.
    private void validateSearchNames(String owner, String patient) {
        if (owner == null || owner.isBlank()
                || patient == null || patient.isBlank()) {
            throw new IllegalArgumentException(
                    "Owner name and patient name are required.");
        }
    }
	
}
