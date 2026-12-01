//AppointmentQueue For Current Day 
//EX: Monday: |First | Max <-Whiskers <- Remy  | Last|
//Because we are not doing time or a queue for the week, it will work according to first to schedule.

public class AppointmentQueue {


//Queue and constructor
    private static class Node{
        Patient_Info patient;//Current patient data
        Node next;//Next Patient

        Node(Patient_Info patient) {
            this.patient = patient;
            this.next = null;
        }
    }
    
    private Node head;//First in Queue
    private Node tail;//Last in Queue
    private int size; //Total number of patients in the days Queue

    public AppointmentQueue(){//Constructor, empty queue
        this.head= null;
        this.tail= null;
        this.size= 0;
    }
  //Queue and constructor

//METHOD: Add emergency patients before regular patients
//Regular patients are added to the back of the queue
public void addToQueue(Patient_Info patient) {
    Node newNode = new Node(patient);

    if (isEmpty()) {
        head = newNode;
        tail = newNode;
    } else if (patient.isEmergency()) {
        if (!head.patient.isEmergency()) {
            newNode.next = head;
            head = newNode;
        } else {
            Node current = head;

            while (current.next != null &&
                   current.next.patient.isEmergency()) {
                current = current.next;
            }

            newNode.next = current.next;
            current.next = newNode;

            if (newNode.next == null) {
                tail = newNode;
            }
        }
    } else {
        tail.next = newNode;
        tail = newNode;
    }

    size++;
}

    //METHOD: Remove patient from queue, when a patient has been handled, vetmanagers may remove them to indicate next patients turn
    public Patient_Info removeFromQueue()
	{
		if(head == null)
		{
			return null;
		}
		
		Patient_Info result = head.patient;
		
		head = head.next;
		size--;
		
		if(head == null)
		{
			tail = null;
		}
		
		return result;
	}
    
    //METHOD: Finds a specific patient and returns the first instance it if found
    public Patient_Info findFirstMatch(String ownerName, String patientName) {
    	if (ownerName == null || patientName == null) {
            return null;
        }
    	
    	String targetOwner = ownerName.trim();
    	String targetPatient = patientName.trim();
    	Node current = head;
    	
    	while (current != null) {
    		if (current.patient != null
                    && current.patient.getOwnerName().trim().equalsIgnoreCase(targetOwner)
                    && current.patient.getPatientName().trim().equalsIgnoreCase(targetPatient)) {
                return current.patient;
            }
            current = current.next;
    	}
    	return null;
    }
    
    //METHOD: Removes a specific appointment using patient name and owner name from queue starting from the head    
    public boolean removeFirstMatch(String ownerName, String patientName) {
    	if(head == null) {
    		return false;
    	}
    	
    	String targetOwner = ownerName.trim();
    	String targetPatient = patientName.trim();
    	
    	//check if head node matches
    	if (head.patient != null
                && head.patient.getOwnerName().trim().equalsIgnoreCase(targetOwner)
                && head.patient.getPatientName().trim().equalsIgnoreCase(targetPatient)) {
            head = head.next;
            if(head == null) {
            	tail = null;
            }
            size--;
        	return true;
    	}
    	
    	Node current = head;
    	while (current.next != null) {
    		if(current.next.patient != null
                    && current.next.patient.getOwnerName().trim().equalsIgnoreCase(targetOwner)
                    && current.next.patient.getPatientName().trim().equalsIgnoreCase(targetPatient)) {
    			if (current.next == tail) {
    				tail = current;
    			}
    			current.next = current.next.next;
    			size--;
    			return true;
    		}
    		current = current.next;
    	}
    	return false;
    }
    
    public GenLL<Patient_Info> toGenLL() {
        GenLL<Patient_Info> list = new GenLL<>();
        Node current = head;
        while (current != null) {
            if (current.patient != null) {
                list.add(current.patient);
            }
            current = current.next;
        }
        return list;
    }

  //METHOD: Check if the queue is empty, if no head its empty
    public boolean isEmpty(){
        return head==null;
    }
    
  //GETTER: Amount of patients in queue
    public int size(){
        return size;
    }


  
  //METHOD: Check the next patient in line's info
    public Patient_Info headInfo(){
        if(isEmpty()){
            return null;
        }
        return head.patient;
    }


	//METHOD: Display all current appointments
	public void displayAppointments(){
		if(isEmpty()){
			System.out.println("No appointments for today!");
			return;
		}
		Node current=head;
		int index=1;
		while(current !=null){
			System.out.println("Appointment #"+index++);
			System.out.println(current.patient.toString());
			System.out.println("______________________");//This formatting isnt tested and was only added for my visual sake, subject ot change
			current= current.next;
		}
	}
	
}

  
