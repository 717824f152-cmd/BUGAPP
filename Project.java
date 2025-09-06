package assign;
import java.util.*;

public class Project {
	private int projectId;
    private String name;
    private String repoUrl;
    private List<Issue> backlog;
    private List<User> team;

    public Project(int projectId, String name, String repoUrl) {
        this.projectId = projectId;
        this.name = name;
        this.repoUrl = repoUrl;
        this.backlog = new ArrayList<>();
        this.team = new ArrayList<>();
    }

    public void addUser(User user) {
        team.add(user);
    }

    public void addIssue(Issue issue) {
        backlog.add(issue);
    }

    public void listIssues() {
        System.out.println("\n--- Project Dashboard: " + name + " ---");
        for (Issue issue : backlog) {
            issue.display(); // polymorphism: Bug/Task
        }
    }

    public void listBySeverity(String severity) {
        System.out.println("\nIssues with severity: " + severity);
        for (Issue issue : backlog) {
            if (issue.getSeverity().equalsIgnoreCase(severity)) {
                issue.display();
            }
        }
    }
}



