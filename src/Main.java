import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.Scanner;

public class Main {
    
    static Scanner scanner = new Scanner(System.in);
    static boolean loggedIn = false;
    static String currentUser = "";
    static CriminalManager criminalManager = new CriminalManager();

    static CaseManager caseManager = new CaseManager();
    static EvidenceManager evidenceManager = new EvidenceManager();
    //static final String CASES_FILE = "data/cases.txt";



    public static void main(String[] args) {
        while (true) {
            showWelcomeScreen();
            int choice = getChoice();
            switch (choice) {
                case 1:
                    login(); // mock login
                    if (loggedIn) showMainMenu();
                    break;
                case 2:
                    System.out.println("Exiting CRIMEX. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    static void showWelcomeScreen() {
        System.out.println("\n======================================");
        System.out.println("   CRIMEX - Criminal Intelligence System");
        System.out.println("======================================");
        System.out.println("1. Login");
        System.out.println("2. Exit");
        System.out.print("Enter your choice: ");
    }

    static int getChoice() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public static String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = md.digest(password.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder();
            for (byte b : hashBytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

static boolean isValidUsername(String username) {
    return username.matches("^[A-Za-z]{8}$");
}

static boolean isValidPassword(String password) {
    return password.length() == 8 &&
           password.matches(".*[A-Za-z].*") &&
           password.matches(".*[0-9].*") &&
           password.matches(".*[^A-Za-z0-9].*");
}


    static void login() {
    System.out.print("\n--- Login ---\nUsername: ");
    String username = scanner.nextLine();
    if (!isValidUsername(username)) {
        System.out.println("Invalid username. Must be exactly 8 alphabetic characters.");
        return;
    }

    System.out.print("Password: ");
    String password = scanner.nextLine();
    if (!isValidPassword(password)) {
        System.out.println("Invalid password. Must be 8 chars with letters, digits, and at least one special character.");
        return;
    }

    String hashedPassword = hashPassword(password);

    try (BufferedReader reader = new BufferedReader(new FileReader("data/users.txt"))) {
        String line;
        while ((line = reader.readLine()) != null) {
            String[] parts = line.split("\\|");
            if (parts.length == 2 && parts[0].equals(username) && parts[1].equals(hashedPassword)) {
                loggedIn = true;
                currentUser = username;
                System.out.println("Login successful. Welcome, " + currentUser + "!");
                return;
            }
        }
    } catch (IOException e) {
        System.out.println("Error reading users file.");
        return;
    }

    System.out.println("Login failed. Invalid credentials.");
}


    static void showMainMenu() {
        while (loggedIn) {
            System.out.println("\n======================================");
            System.out.println("          CRIMEX MAIN MENU");
            System.out.println("======================================");
            System.out.println("1. Criminal Records Management");
            System.out.println("2. Case Management");
            System.out.println("3. Evidence Chain Module");
            System.out.println("4. Logout");
            System.out.print("Enter your choice: ");

            int choice = getChoice();
            switch (choice) {
                case 1: showCriminalMenu(); break;
                case 2: showCaseMenu(); break;
                case 3: showEvidenceMenu(); break;
                case 4:
                    System.out.println("Logging out...");
                    loggedIn = false;
                    currentUser = "";
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    static void showCriminalMenu() {
        while (true) {
            System.out.println("\n------ Criminal Records ------");
            System.out.println("1. Add Criminal Record");
            System.out.println("2. Update Criminal Record");
            System.out.println("3. Delete Criminal Record");
            System.out.println("4. View All Criminals");
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter your choice: ");
            int choice = getChoice();
    
            switch (choice) {
                case 1: criminalManager.addCriminal(scanner); break;
                case 2: criminalManager.updateCriminal(scanner); break;
                case 3: criminalManager.deleteCriminal(scanner); break;
                case 4: criminalManager.viewAll(); break;
                case 5: return;
                default: System.out.println("Invalid choice.");
            }
        }
    }


    static void showCaseMenu() {
        caseManager.loadCases("data/cases.txt");
        while (true) {
            System.out.println("\n------ Case Management ------");
            System.out.println("1. Create New Case");
            System.out.println("2. Assign Criminals to Case");
            System.out.println("3. Update Case Status");
            System.out.println("4. Update Entire Case");
            System.out.println("5. View All Cases");
            System.out.println("6. Delete Case");
            System.out.println("7. Back to Main Menu");
            System.out.print("Enter your choice: ");
            int choice = getChoice();
    
            switch (choice) {
                case 1:
                    caseManager.createNewCase(scanner);
                    caseManager.saveCases("data/cases.txt");
                    break;
                case 2:
                    caseManager.assignCriminalsToCase(scanner);
                    caseManager.saveCases("data/cases.txt");
                    break;
                case 3:
                    caseManager.updateCaseStatus(scanner);
                    caseManager.saveCases("data/cases.txt");
                    break;
                case 4:
                    caseManager.interactiveUpdateCase(scanner);
                    //caseManager.saveCases("data/cases.txt");
                    break;
                case 5:
                    caseManager.viewAllCases();
                    break;
                case 6:
                    caseManager.interactiveDeleteCase(scanner);
                    break;
                case 7:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
    


    static void showEvidenceMenu() {
        //EvidenceManager evidenceManager = new EvidenceManager();
       // evidenceManager.loadEvidence();  // Load evidence data when entering the menu
       evidenceManager.loadAllEvidence();

    
        while (true) {
            System.out.println("\n------ Evidence Management ------");
            System.out.println("1. Add Evidence to Case");
            System.out.println("2. View All Evidence for a Case");
            System.out.println("3. Remove Evidence from Case");
            System.out.println("4. Update Evidence for a Case");
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter your choice: ");
            int choice = getChoice();
    
            switch (choice) {
                case 1:
                    evidenceManager.addEvidence(scanner);  // Add evidence
                    evidenceManager.saveEvidence();  // Save updated evidence
                    break;
                case 2:
                    evidenceManager.viewAllEvidence(scanner);  // View all evidence for a case
                    break;
                case 3:
                    evidenceManager.removeEvidence(scanner);  // Remove evidence from a case
                    evidenceManager.saveEvidence();  // Save updated evidence
                    break;
                case 4:
                    evidenceManager.updateEvidence(scanner);
                    evidenceManager.saveEvidence();
                    break;
                case 5:
                    return;  // Go back to the main menu
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
    
    
    
}

