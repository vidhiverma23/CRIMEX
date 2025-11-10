import java.io.*;
import java.util.Scanner;

public class CriminalManager {
    private Criminal[] criminals = new Criminal[100];
    private int size = 0;
    private final String FILE_PATH = "data/criminals.txt";

    public CriminalManager() {
        loadFromFile();
    }

    private void loadFromFile() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = br.readLine()) != null) {
                Criminal c = Criminal.fromFileString(line);
                if (c != null) criminals[size++] = c;
            }
        } catch (IOException e) {
            System.out.println("Error reading criminal data file.");
        }
    }

    private void saveToFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (int i = 0; i < size; i++) {
                bw.write(criminals[i].toFileString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving criminal data.");
        }
    }

    private boolean isIDUnique(String id) {
        for (int i = 0; i < size; i++) {
            if (criminals[i].id.equals(id)) {
                return false;
            }
        }
        return true;
    }

    public void addCriminal(Scanner scanner) {
        System.out.print("Enter ID: ");
        String id = scanner.nextLine();
        if (!isIDUnique(id)) {
            System.out.println("A criminal with this ID already exists!");
            return;
        }

        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Age: ");
        int age = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter Crime Type: ");
        String crimeType = scanner.nextLine();
        System.out.print("Enter Crime Severity (Low/Medium/High): ");
        String severity = scanner.nextLine();
        System.out.print("Enter Linked Case IDs (comma-separated, or leave blank): ");
        String caseInput = scanner.nextLine();
        String[] cases = caseInput.isEmpty() ? new String[0] : caseInput.split(",");
    
        criminals[size++] = new Criminal(id, name, age, crimeType, severity, cases);
        saveToFile();
        System.out.println("Criminal added successfully.");
    }

    public void viewAll() {
        System.out.println("\n-- Criminal List --");
        for (int i = 0; i < size; i++) {
            criminals[i].display();
        }
    }

    public void deleteCriminal(Scanner scanner) {
        System.out.print("Enter ID to delete: ");
        String id = scanner.nextLine();
        for (int i = 0; i < size; i++) {
            if (criminals[i].id.equals(id)) {
                // Shift left
                for (int j = i; j < size - 1; j++) {
                    criminals[j] = criminals[j + 1];
                }
                size--;
                saveToFile();
                System.out.println("Criminal deleted.");
                return;
            }
        }
        System.out.println("ID not found.");
    }

    public void updateCriminal(Scanner scanner) {
        System.out.print("Enter ID of criminal to update: ");
    String id = scanner.nextLine();
    for (int i = 0; i < size; i++) {
        if (criminals[i].id.equals(id)) {
            System.out.println("Leave field blank to keep current value.");

            System.out.print("Enter new name (" + criminals[i].name + "): ");
            String name = scanner.nextLine();
            if (!name.isEmpty()) criminals[i].name = name;

            System.out.print("Enter new age (" + criminals[i].age + "): ");
            String ageInput = scanner.nextLine();
            if (!ageInput.isEmpty()) criminals[i].age = Integer.parseInt(ageInput);

            System.out.print("Enter new crime type (" + criminals[i].crimeType + "): ");
            String crimeType = scanner.nextLine();
            if (!crimeType.isEmpty()) criminals[i].crimeType = crimeType;

            System.out.print("Enter new severity (" + criminals[i].severity + "): ");
            String severity = scanner.nextLine();
            if (!severity.isEmpty()) criminals[i].severity = severity;

            System.out.print("Enter new linked case IDs (comma-separated, " + String.join(",", criminals[i].linkedCaseIDs) + "): ");
            String cases = scanner.nextLine();
            if (!cases.isEmpty()) criminals[i].linkedCaseIDs = cases.split(",");

            saveToFile();
            System.out.println("Criminal updated successfully.");
            return;
        }
    }
    System.out.println("Criminal ID not found.");
    }
}
