import java.io.FileNotFoundException;
import java.util.Set;

public class Veternarian_Aid_BE {
	// Stores every appointment ever made (one Patient_Info per visit).
	private GenLL<Patient_Info> appointmentRecords;
	private AppointmentQueue appointmentQueue;
	private GenLL<Doctor_Info> doctorRecords;

	public Veternarian_Aid_BE()
	{
		try 
		{
			appointmentRecords = PatientFileHandler.loadPatients();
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
		PatientFileHandler.savePatients(appointmentRecords); // saves to patient records to file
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
	

	
	
}
