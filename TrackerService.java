package assign;

public class TrackerService {
	public Issue createIssue(int id, String title, String desc, String severity) {
        return new Issue(id, title, desc, severity);
    }

    public void assignIssue(Issue issue, User user) {
        issue.assignTo(user);
    }

    public void updateStatus(Issue issue, String status) {
        issue.changeStatus(status);
    }
}


