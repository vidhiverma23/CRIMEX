public class Criminal {
    public String id;
    public String name;
    public int age;
    public String crimeType;
    public String severity;
    public String[] linkedCaseIDs;

    public Criminal(String id, String name, int age, String crimeType, String severity, String[] linkedCaseIDs) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.crimeType = crimeType;
        this.severity = severity;
        this.linkedCaseIDs = linkedCaseIDs;
    }

    public String toFileString() {
        String caseList = String.join(",", linkedCaseIDs);
        return id + "|" + name + "|" + age + "|" + crimeType + "|" + severity + "|" + caseList;
    }

    public static Criminal fromFileString(String line) {
        String[] parts = line.split("\\|");
        if (parts.length != 6) return null;
        String[] cases = parts[5].isEmpty() ? new String[0] : parts[5].split(",");
        return new Criminal(parts[0], parts[1], Integer.parseInt(parts[2]), parts[3], parts[4], cases);
    }

    public void display() {
        System.out.printf("ID: %s | Name: %s | Age: %d | Crime Type: %s | Severity: %s | Cases: %s\n",
                id, name, age, crimeType, severity, String.join(", ", linkedCaseIDs));
    }
}
