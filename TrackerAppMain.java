package assign;

public class TrackerAppMain {

	public static void main(String[] args) {
		User dev = new User(1, "Alice", "Developer", "alice@mail.com");
        User qa = new User(2, "Bob", "QA", "bob@mail.com");
        Manager mgr = new Manager(3, "Charlie", "charlie@mail.com");

        // Create Project
        Project project = new Project(101, "BugTracker", "github.com/repo/bugtracker");
        project.addUser(dev);
        project.addUser(qa);
        project.addUser(mgr);

        // Create Issues
        Issue bug1 = new Bug(201, "NullPointer Exception", "Crash on login", "High");
        Issue task1 = new Task(202, "Add Dark Mode", "Implement dark theme", "Medium");

        project.addIssue(bug1);
        project.addIssue(task1);

        // Tracker service
        TrackerService service = new TrackerService();

        // Assign & update workflow
        service.assignIssue(bug1, dev);
        service.updateStatus(bug1, "IN_PROGRESS");
        service.updateStatus(bug1, "RESOLVED");
        mgr.approveIssue(bug1);
        service.updateStatus(bug1, "CLOSED");

        service.assignIssue(task1, qa);
        service.updateStatus(task1, "IN_PROGRESS");

        // Display dashboards
        project.listIssues();
        project.listBySeverity("High");
    }



	}


