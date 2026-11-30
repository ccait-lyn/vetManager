import java.util.Set;

public class Doctor_Info {
////DOCTOR INFO
	private String doctorName;// Name of the veterinarian
	
	private Set<Species> speciesExperience; //Species the vet can treat
	private Set<Behavior> handledBehaviors;//Specific behaviors a vet can handle
	private Set<Availability> availability; //availability
	
	private boolean acceptsInsurance; //whether the doctor accepts insurance
	private boolean isSurgeon; //qualified to do surgries
	private boolean isDentist;// Qaulified to do dental
	private int patientsHelped;//a amount to see how many patients a doctor has helped
////DOCTOR INFO
	

///CONSTRUCTOR
	public Doctor_Info(String doctorName, Set<Species> speciesExperience,
					   Set<Behavior> handledBehaviors, Set<Availability> 
					   availableDays, boolean acceptsInsurance, boolean isSurgeon, boolean isDentist,
					   int patientsHelped)
	{
        setDoctorName(doctorName);
        setSupportedSpecies(speciesExperience);
        setHandledBehaviors(handledBehaviors);
        setAvailableDays(availableDays);

        this.acceptsInsurance = acceptsInsurance;
        this.isSurgeon = isSurgeon;
        this.isDentist = isDentist;
        this.patientsHelped = patientsHelped;
	}

///CONSTRUCTOR

	
///GETTERS
	public String getDoctorName(){
		return doctorName;
	}

	public Set<Species> getSupportedSpecies() {
		return speciesExperience;
	}

	public Set<Behavior> getHandledBehaviors(){
		return handledBehaviors;
	}

	public Set<Availability> getAvailableDays(){
		return availability;
	}

	public int getPatientsHelped() {
	    return patientsHelped;
	}

	
	public boolean acceptsInsurance(){
		return acceptsInsurance;
	}

	public boolean isSurgeon(){
		return isSurgeon;
	}
	
	public boolean isDentist() {
		return isDentist;
	}
///GETTERS



////SETTERS
    public void setDoctorName(String doctorName) {
        if (doctorName == null || doctorName.isBlank()) {
            throw new IllegalArgumentException(
                "Doctor name cannot be empty."
            );
        }
        this.doctorName = doctorName;
    }

    public void setSupportedSpecies(Set<Species> speciesExperience) {
        if (speciesExperience == null || speciesExperience.isEmpty()) {
            throw new IllegalArgumentException(
                "Doctor must support at least one species."
            );
        }
        this.speciesExperience = speciesExperience;
    }

    public void setHandledBehaviors(Set<Behavior> handledBehaviors) {
        if (handledBehaviors == null || handledBehaviors.isEmpty()) {
            throw new IllegalArgumentException(
                "Doctor must handle at least one behavior."
            );
        }
        this.handledBehaviors = handledBehaviors;
    }

    public void setAvailableDays(Set<Availability> availableDays) {
        if (availableDays == null || availableDays.isEmpty()) {
            throw new IllegalArgumentException(
                "Doctor must have at least one available day."
            );
        }
        this.availability = availableDays;
    }

    public void setAcceptsInsurance(boolean acceptsInsurance) {
        this.acceptsInsurance = acceptsInsurance;
    }

    public void setSurgeon(boolean isSurgeon) {
        this.isSurgeon = isSurgeon;
    }

    public void setDentist(boolean isDentist) {
        this.isDentist = isDentist;
    }
    
    public void incrementPatientsHelped() {
        patientsHelped++;
    }

////SETTERS



////METHODS
	public boolean canTreatPatient(Patient_Info patient){
		
		if (patient == null) {
		    throw new IllegalArgumentException("Patient cannot be null.");
		}
		
		//check if emergency to override
		boolean speciesMatch = patient.isEmergency() || speciesExperience.contains(patient.getSpecies()) || speciesExperience.contains(Species.OTHER);//Check if there is a match for species and their experience
		
		boolean behaviorMatch = handledBehaviors.contains(patient.getBehavior()); //check to see if the vet can handle the animals behavior
		
		//check if available
		boolean available = false; //default is no
		if(this.availability.contains(Availability.ANYDAY)
			|| patient.getAvailability().contains(Availability.ANYDAY)){ //check if anyday is present, if present then they are available
			available = true;
		}
		else {
	
			for(Availability day : patient.getAvailability()){ //Else check every day within set to see if one matches
				if(this.availability.contains(day)){
					available = true;
					break;
				}
			}
		}

		//check if surgeon or dentist
		boolean surgeryMatch=true;
		if (patient.getVisitReason() == reasonForVisit.SURGERY){
			surgeryMatch = this.isSurgeon;
		}
		boolean dentistMatch=true;
		if (patient.getVisitReason() == reasonForVisit.DENTAL) {
			dentistMatch=this.isDentist;
		}

		return speciesMatch && behaviorMatch && available && surgeryMatch&&dentistMatch; //if all is true then returns true for FE
	}

	// toString(): Method that turns all the attributes of the doctor info into a string. Used to display a doctor's info.
	public String toString()
    {
        return "Name: " + this.doctorName + "\n"
        + "Species Experience: " + this.speciesExperience + "\n"
        + "Handled Behaviors: " + this.handledBehaviors + "\n"
        + "Availability: " + this.availability + "\n"
        + "Accepts Insurance: " + (this.acceptsInsurance ? "Yes" : "No") + "\n"
        + "Licensed Surgeon: " + (this.isSurgeon ? "Yes" : "No") + "\n"
        + "Licensed Dentist: " + (this.isDentist ? "Yes" : "No") + "\n"
        + "Patients Helped: " + patientsHelped ;
    }

	
}