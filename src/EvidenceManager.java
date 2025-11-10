import java.io.*;
import java.util.*;

public class EvidenceManager {

    private static final Map<Integer, Stack<String>> caseEvidenceMap = new HashMap<>();

    // Method to load evidence from file
    public static void loadEvidence(int caseID) {
        caseEvidenceMap.put(caseID, new Stack<>());
        try (BufferedReader br = new BufferedReader(new FileReader("data/evidence.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                // Skip empty lines or malformed lines
                if (line.trim().isEmpty()) {
                    continue;  // Skip empty lines
                }
                String[] parts = line.split(",");
                if (parts.length != 2) {
                    System.out.println("Skipping malformed line: " + line);
                    continue;  // Skip malformed lines
                }
    
                try {
                    int loadedCaseID = Integer.parseInt(parts[0].trim());  // Parse the case ID
                    String evidenceDescription = parts[1].trim();  // Get the evidence description
    
                    if (loadedCaseID == caseID) {
                        caseEvidenceMap.get(caseID).push(evidenceDescription);
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Skipping line with invalid case ID: " + line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading evidence: " + e.getMessage());
        }
    }
    

    // Method to save all evidence to file
    public void saveEvidence() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("data/evidence.txt"))) {
            for (Map.Entry<Integer, Stack<String>> entry : caseEvidenceMap.entrySet()) {
                int caseID = entry.getKey();
                Stack<String> stack = entry.getValue();
                for (String evidence : stack) {
                    bw.write(caseID + "," + evidence);
                    bw.newLine();
                }
            }
        } catch (IOException e) {
            System.out.println("Error saving evidence: " + e.getMessage());
        }
    }
    

    // Method for adding evidence to a specific case
    public void addEvidence(Scanner scanner) {
        System.out.print("Enter Case ID: ");
        int caseID = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Enter evidence description: ");
        String description = scanner.nextLine().trim();

        caseEvidenceMap.putIfAbsent(caseID, new Stack<>());
        caseEvidenceMap.get(caseID).push(description);
        System.out.println("Evidence added to Case ID: " + caseID);
    }

    // Method for removing the latest evidence from a case
    public void removeEvidence(Scanner scanner) {
        System.out.print("Enter Case ID: ");
        int caseID = Integer.parseInt(scanner.nextLine().trim());

        Stack<String> evidenceStack = caseEvidenceMap.get(caseID);
        if (evidenceStack == null || evidenceStack.isEmpty()) {
            System.out.println("No evidence to remove for Case ID: " + caseID);
        } else {
            evidenceStack.pop();
            System.out.println("Last evidence removed from Case ID: " + caseID);
        }
    }

    // Method for viewing all evidence for a specific case
    public void viewAllEvidence(Scanner scanner) {
        System.out.print("Enter Case ID: ");
        int caseID = Integer.parseInt(scanner.nextLine().trim());

        Stack<String> evidenceStack = caseEvidenceMap.get(caseID);
        if (evidenceStack == null || evidenceStack.isEmpty()) {
            System.out.println("No evidence found for Case ID: " + caseID);
        } else {
            System.out.println("\n--- Evidence for Case ID: " + caseID + " ---");
            for (String evidence : evidenceStack) {
                System.out.println(evidence);
            }
            System.out.println("-------------------------------");
        }
    }

    public void loadAllEvidence() {
        caseEvidenceMap.clear(); // Reset
        try (BufferedReader br = new BufferedReader(new FileReader("data/evidence.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(",", 2); // Use limit to handle commas in description
                if (parts.length != 2) continue;
    
                int caseID = Integer.parseInt(parts[0].trim());
                String description = parts[1].trim();
    
                caseEvidenceMap.putIfAbsent(caseID, new Stack<>());
                caseEvidenceMap.get(caseID).push(description);
            }
        } catch (IOException e) {
            System.out.println("Error loading evidence: " + e.getMessage());
        }
    }

    public void updateEvidence(Scanner scanner) {
        System.out.print("Enter Case ID: ");
        int caseID;
        try {
            caseID = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid case ID.");
            return;
        }
    
        Stack<String> stack = caseEvidenceMap.get(caseID);
        if (stack == null || stack.isEmpty()) {
            System.out.println("No evidence found for this case.");
            return;
        }
    
        // Display evidence with index
        List<String> evidenceList = new ArrayList<>(stack); // Convert to list for indexed access
        Collections.reverse(evidenceList); // Reverse to show in proper order
        System.out.println("\n--- Evidence for Case " + caseID + " ---");
        for (int i = 0; i < evidenceList.size(); i++) {
            System.out.println((i + 1) + ". " + evidenceList.get(i));
        }
    
        System.out.print("Enter the number of the evidence to update: ");
        int index;
        try {
            index = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number.");
            return;
        }
    
        if (index < 1 || index > evidenceList.size()) {
            System.out.println("Invalid choice.");
            return;
        }
    
        System.out.print("Enter new description: ");
        String newDescription = scanner.nextLine().trim();
    
        evidenceList.set(index - 1, newDescription); // Update item
    
        // Convert back to stack (in original reverse order)
        Stack<String> newStack = new Stack<>();
        for (int i = evidenceList.size() - 1; i >= 0; i--) {
            newStack.push(evidenceList.get(i));
        }
        caseEvidenceMap.put(caseID, newStack);
    
        System.out.println("Evidence updated successfully.");
    }
        
    
    
}
