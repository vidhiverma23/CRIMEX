public class Case {
    int caseID;
    String title;
    String description;
    String status; // Open or Closed
    String linkedCriminalIDs; // comma-separated

    public Case(int caseID, String title, String description, String status, String linkedCriminalIDs) {
        this.caseID = caseID;
        this.title = title;
        this.description = description;
        this.status = status;
        this.linkedCriminalIDs = linkedCriminalIDs;
    }

    public String toFileString() {
        return caseID + "|" + title + "|" + description + "|" + status + "|" + linkedCriminalIDs;
    }

    public static Case fromFileString(String line) {
        String[] parts = line.split("\\|");
        if (parts.length != 5) return null;
        int id = Integer.parseInt(parts[0]);
        return new Case(id, parts[1], parts[2], parts[3], parts[4]);
    }
}
