import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;
import java.io.BufferedWriter;
import java.io.IOException;

public class LeClinicDr {

    public static void main(String[] args) throws ParseException, IOException {
        SortedABPriQ<Patientt> patientQ = new SortedABPriQ<>();
        SortedABPriQ<Patientt> processedQ = new SortedABPriQ<>();

        int options;

        Patientt patient = new Patientt();

        File file = new File("C:\\Users\\guill\\OneDrive\\Archivos PC Acer 2\\CARTAS\\Documentos\\Eclipse folder\\LeClinikFinal\\Patients");
        Scanner scan = new Scanner(file);
        Scanner scan1 = new Scanner(System.in);
        Date currentDate = new Date();

        String[] stringArray = null;

        while (scan.hasNext()) {
            String textLine = scan.nextLine();
            stringArray = textLine.split(",");
            patient = new Patientt(Integer.parseInt(stringArray[0]), stringArray[1], stringArray[2], stringArray[3], stringArray[4], stringArray[5]);
            patientQ.enqueue(patient);
        }

        while (true) {

            do {
                System.out.println(" ");
                System.out.println("Welcome to Le Clinik!");
                System.out.println(" ");
                System.out.println("1. View the patient waiting list.");
                System.out.println("2. View the list of attended patients.");
                System.out.println("3. Search for a patient by ID.");
                System.out.println("4. Process patients.");
                System.out.println("5. Reports: average waiting time.");
                System.out.println("0. Exit.");

                options = scan1.nextInt();

                switch (options) {

                    case 1:
                        SimpleDateFormat timeFormat = new SimpleDateFormat("hh:mm:ss");
                        System.out.println("Patient arrival time: " + timeFormat.format(currentDate));
                        System.out.println(patientQ);
                        break;

                    case 2:
                        System.out.println(processedQ);
                        break;

                    case 3:
                        System.out.println("Enter the patient's ID:");
                        int searchId = scan1.nextInt();
                        searchPatientById(patientQ, searchId);
                        break;

                    case 4:
                        if (!patientQ.isEmpty()) {
                            // Process the patient at the front of the queue
                            Patientt currentPatient = patientQ.dequeue();
                            currentPatient.setProcessingTime(new Date()); // Set the processing date
                            processedQ.enqueue(currentPatient);

                            // Update the current date
                            currentDate = new Date(); // <-- Update currentDate here

                            SimpleDateFormat timeFormat1 = new SimpleDateFormat("hh:mm:ss");
                            System.out.println("Patient processed at " + timeFormat1.format(currentDate) + ":");
                            System.out.println(currentPatient);
                        } else {
                            System.out.println("There are no patients waiting to be processed.");
                        }
                        break;

                    case 5:
                        if (!processedQ.isEmpty()) {
                            displayEntryExitTimes(processedQ);
                        } else {
                            System.out.println("There are no processed patients to show entry and exit times.");
                        }
                        break;

                    case 0:
                        System.out.println("Thank you for using");
                        try (PrintWriter writer = new PrintWriter("C:\\Users\\guill\\OneDrive\\Archivos PC Acer 2\\CARTAS\\Documentos\\Eclipse folder\\LeClinikFinal\\Patients2")) {
                            while (!processedQ.isEmpty()) {
                                writer.println(processedQ.dequeue());
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        break;

                    default:
                        System.out.println("Invalid option. Please enter a valid option.");
                }
            } while (options != 0);
        }
    }

    private static void searchPatientById(SortedABPriQ<Patientt> patientQ, int searchId) {
        boolean found = false;
        SortedABPriQ<Patientt> tempQueue = new SortedABPriQ<>();

        while (!patientQ.isEmpty()) {
            Patientt currentPatient = patientQ.dequeue();
            tempQueue.enqueue(currentPatient);

            if (currentPatient.getId() == searchId) {
                System.out.println("Patient found:");
                System.out.println(currentPatient);
                found = true;
                break;
            }
        }

        // Return patients to the original queue
        while (!tempQueue.isEmpty()) {
            patientQ.enqueue(tempQueue.dequeue());
        }

        if (!found) {
            System.out.println("Patient not found with the provided ID.");
        }
    }

    private static void displayEntryExitTimes(SortedABPriQ<Patientt> processedQ) {
        int totalPatients = 0;
        long totalWaitTime = 0;

        while (!processedQ.isEmpty()) {
            Patientt processedPatient = processedQ.dequeue();
            Date arrivalTime = processedPatient.getEntryTime();
            Date processingTime = processedPatient.getProcessingTime();

            // Calculate waiting time in milliseconds
            long waitTime = processingTime.getTime() - arrivalTime.getTime();

            // Convert waiting time to minutes
            long waitTimeInMinutes = waitTime / (60 * 1000);

            // Display patient details
            SimpleDateFormat timeFormat = new SimpleDateFormat("hh:mm:ss");
            System.out.println("Patient ID: " + processedPatient.getId());
            System.out.println("Entry time: " + timeFormat.format(arrivalTime));
            System.out.println("Exit time: " + timeFormat.format(processingTime));
            System.out.println("Time being attended: " + waitTimeInMinutes + " minutes");
            System.out.println("--------------");

            // Accumulate times to calculate the average
            totalWaitTime += waitTime;
            totalPatients++;
        }

        // Calculate the average if there are processed patients
        if (totalPatients > 0) {
            double averageWaitTime = (double) totalWaitTime / totalPatients / (60 * 1000); // Convert to minutes
            System.out.println("Average waiting time: " + averageWaitTime + " minutes");
        } else {
            System.out.println("There are no processed patients to show entry and exit times.");
        }
    }
}