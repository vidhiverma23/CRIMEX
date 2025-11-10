import java.io.*;
import java.util.Scanner;

public class CaseManager {
    private CaseNode head;

    public void createNewCase(Scanner scanner) {
    System.out.print("Enter Case ID: ");
    int id = Integer.parseInt(scanner.nextLine().trim());

    if (findCaseById(id) != null) {
        System.out.println("Case ID already exists.");
        return;
    }

    System.out.print("Enter Title: ");
    String title = scanner.nextLine().trim();

    System.out.print("Enter Description: ");
    String desc = scanner.nextLine().trim();

    System.out.print("Enter Status (Open/Closed): ");
    String status = scanner.nextLine().trim();

    System.out.print("Enter Linked Criminal IDs (comma-separated): ");
    String linked = scanner.nextLine().trim();

    addCase(id, title, desc, status, linked);
    System.out.println("Case created successfully.");
}

public void assignCriminalsToCase(Scanner scanner) {
    System.out.print("Enter Case ID to assign criminals: ");
    int id = Integer.parseInt(scanner.nextLine().trim());

    Case c = findCaseById(id);
    if (c == null) {
        System.out.println("Case ID not found.");
        return;
    }

    System.out.println("Current linked IDs: " + c.linkedCriminalIDs);
    System.out.print("Enter new Criminal IDs (comma-separated): ");
    String newIDs = scanner.nextLine().trim();

    updateCase(id, c.title, c.description, c.status, newIDs);
    System.out.println("Criminals assigned successfully.");
}

public void updateCaseStatus(Scanner scanner) {
    System.out.print("Enter Case ID to update status: ");
    int id = Integer.parseInt(scanner.nextLine().trim());

    Case c = findCaseById(id);
    if (c == null) {
        System.out.println("Case ID not found.");
        return;
    }

    System.out.print("Enter new Status (Open/Closed): ");
    String status = scanner.nextLine().trim();

    updateCase(id, c.title, c.description, status, c.linkedCriminalIDs);
    System.out.println("Status updated successfully.");
}


    public void loadCases(String filePath) {
        head = null;
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                Case c = Case.fromFileString(line);
                if (c != null) addToList(c);
            }
        } catch (IOException e) {
            System.out.println("Error reading cases file: " + e.getMessage());
        }
    }

    private void addToList(Case c) {
        CaseNode newNode = new CaseNode(c);
        if (head == null) {
            head = newNode;
        } else {
            CaseNode temp = head;
            while (temp.next != null) temp = temp.next;
            temp.next = newNode;
        }
    }

    public void saveCases(String filePath) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            CaseNode temp = head;
            while (temp != null) {
                bw.write(temp.data.toFileString());
                bw.newLine();
                temp = temp.next;
            }
        } catch (IOException e) {
            System.out.println("Error writing cases file: " + e.getMessage());
        }
    }

    public void addCase(int id, String title, String desc, String status, String linkedIDs) {
        if (findCaseById(id) != null) {
            System.out.println("Case ID already exists.");
            return;
        }
        Case newCase = new Case(id, title, desc, status, linkedIDs);
        addToList(newCase);
        System.out.println("Case added successfully.");
    }

    public void updateCase(int id, String newTitle, String newDesc, String newStatus, String newLinkedIDs) {
        CaseNode temp = head;
        while (temp != null) {
            if (temp.data.caseID == id) {
                temp.data.title = newTitle;
                temp.data.description = newDesc;
                temp.data.status = newStatus;
                temp.data.linkedCriminalIDs = newLinkedIDs;
                System.out.println("Case updated.");
                return;
            }
            temp = temp.next;
        }
        System.out.println("Case ID not found.");
    }

    public void interactiveUpdateCase(Scanner scanner) {
        System.out.print("Enter Case ID to update: ");
        int id = Integer.parseInt(scanner.nextLine().trim());
    
        Case c = findCaseById(id);
        if (c == null) {
            System.out.println("Case ID not found.");
            return;
        }
    
        System.out.println("Leave field empty to keep existing value.");
    
        System.out.print("New Title [" + c.title + "]: ");
        String newTitle = scanner.nextLine().trim();
        if (newTitle.isEmpty()) newTitle = c.title;
    
        System.out.print("New Description [" + c.description + "]: ");
        String newDesc = scanner.nextLine().trim();
        if (newDesc.isEmpty()) newDesc = c.description;
    
        System.out.print("New Status [" + c.status + "]: ");
        String newStatus = scanner.nextLine().trim();
        if (newStatus.isEmpty()) newStatus = c.status;
    
        System.out.print("New Linked Criminal IDs [" + c.linkedCriminalIDs + "]: ");
        String newLinked = scanner.nextLine().trim();
        if (newLinked.isEmpty()) newLinked = c.linkedCriminalIDs;
    
        updateCase(id, newTitle, newDesc, newStatus, newLinked);
        System.out.println("Case updated successfully.");
    }
    

    public void deleteCase(int id) {
        if (head == null) return;
        if (head.data.caseID == id) {
            head = head.next;
            System.out.println("Case deleted.");
            return;
        }
        CaseNode prev = head;
        CaseNode curr = head.next;
        while (curr != null) {
            if (curr.data.caseID == id) {
                prev.next = curr.next;
                System.out.println("Case deleted.");
                return;
            }
            prev = curr;
            curr = curr.next;
        }
        System.out.println("Case ID not found.");
    }

    public void interactiveDeleteCase(Scanner scanner) {
        System.out.print("Enter Case ID to delete: ");
        int id;
        try {
            id = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID format.");
            return;
        }
    
        Case existing = findCaseById(id);
        if (existing == null) {
            System.out.println("Case ID not found.");
            return;
        }
    
        System.out.print("Are you sure you want to delete this case? (y/n): ");
        String confirm = scanner.nextLine().trim().toLowerCase();
        if (confirm.equals("y")) {
            deleteCase(id);
        } else {
            System.out.println("Deletion cancelled.");
        }
    }
    

    public void viewAllCases() {
        CaseNode temp = head;
        if (temp == null) {
            System.out.println("No cases found.");
            return;
        }
        System.out.println("\n--- All Cases ---");
        while (temp != null) {
            Case c = temp.data;
            System.out.println("ID: " + c.caseID);
            System.out.println("Title: " + c.title);
            System.out.println("Description: " + c.description);
            System.out.println("Status: " + c.status);
            System.out.println("Linked Criminals: " + c.linkedCriminalIDs);
            System.out.println("------------------------");
            temp = temp.next;
        }
    }

    public Case findCaseById(int id) {
        CaseNode temp = head;
        while (temp != null) {
            if (temp.data.caseID == id) return temp.data;
            temp = temp.next;
        }
        return null;
    }
}
