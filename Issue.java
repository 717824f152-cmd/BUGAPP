package assign;

public class Issue {
	private int issueId;
    private String title;
    private String description;
    private String severity;  // Low, Medium, High
    private String status;    // NEW, IN_PROGRESS, RESOLVED, CLOSED
    private User assignee;

    public Issue(int issueId, String title, String description, String severity) {
        this.issueId = issueId;
        this.title = title;
        this.description = description;
        this.severity = severity;
        this.status = "NEW"; // default
    }

    // Overloaded methods (createIssue with/without tags/attachments)
    public void createIssue(String title, String description) {
        System.out.println("Created Issue: " + title + " | " + description);
    }

    public void createIssue(String title, String description, String[] tags) {
        System.out.println("Created Issue with tags: " + title + " | " + String.join(",", tags));
    }

    // Getters & setters
    public int getIssueId() { return issueId; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getSeverity() { return severity; }
    public String getStatus() { return status; }
    public User getAssignee() { return assignee; }

    public void assignTo(User user) {
        this.assignee = user;
        System.out.println("Issue " + title + " assigned to " + user.getName());
    }

    public void changeStatus(String newStatus) {
        this.status = newStatus;
        System.out.println("Issue " + title + " changed to status: " + status);
    }

    // Overridable display method
    public void display() {
        System.out.println("Issue#" + issueId + " [" + severity + "] " + title + 
                           " (" + status + ") - Assigned to: " +
                           (assignee != null ? assignee.getName() : "Unassigned"));
    }
}



