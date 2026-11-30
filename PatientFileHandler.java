import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;
import java.util.Set;
import java.util.EnumSet;

public class PatientFileHandler {

    // Saves a list of appointments to the given file (used for both patients.txt and queue.txt).
    public static void savePatients(GenLL<Patient_Info> patients, String fileName) throws FileNotFoundException 
    {

        PrintWriter output = new PrintWriter(fileName);

        for (int i = 0; i < patients.size(); i++) 
        {
            Patient_Info patient = patients.get(i);

            output.println(
                    patient.getOwnerName() + "|"
                    + patient.getPatientName() + "|"
                    + patient.getInsurance() + "|"
                    + patient.getSpecies() + "|"
                    + patient.getBehavior() + "|"
                    + patient.getVaccinated() + "|"
                    + patient.getVisitReason() + "|"
                    + patient.isEmergency() + "|"
                    + joinDays(patient.getAvailability()));
        }

        output.close();
    }

    // Loads a list of appointments from the given file (used for both patients.txt and queue.txt).
    public static GenLL<Patient_Info> loadPatients(String fileName) throws FileNotFoundException 
    {

        GenLL<Patient_Info> patients = new GenLL<>();
        File file = new File(fileName);
        
        Scanner input = new Scanner(file);

        while (input.hasNextLine()) 
        {
            String line = input.nextLine();

            if (!line.isEmpty()) {
                String[] parts = line.split("\\|");

                if (parts.length != 9) 
                {
                    input.close();
                    throw new IllegalArgumentException("Invalid patient record: " + line);
                }

                Set<Availability> days = EnumSet.noneOf(Availability.class);

                for (String value : parts[8].split(",")) 
                {
                    days.add(Availability.valueOf(value));
                }

                Patient_Info patient = new Patient_Info(
                        parts[0], parts[1],
                        Boolean.parseBoolean(parts[2]),
                        Species.valueOf(parts[3]),
                        Behavior.valueOf(parts[4]),
                        Boolean.parseBoolean(parts[5]),
                        reasonForVisit.valueOf(parts[6]),
                        Boolean.parseBoolean(parts[7]),
                        days);

                patients.add(patient);
            }
        }

        input.close();
        return patients;
    }

    private static String joinDays(Set<Availability> days) 
    {
        String result = "";

        for (Availability day : days) 
        {
            if (!result.isEmpty()) result += ",";
            result += day.toString();
        }

        return result;
    }
}