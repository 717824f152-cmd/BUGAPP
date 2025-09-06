package assign;

public class Manager extends User {
    public Manager(int id, String name, String email) {
        super(id, name, "Manager", email);
    }

    // Method overriding (approval action)
    public void approveIssue(Issue issue) {
        System.out.println("Manager " + getName() + " approved issue: " + issue.getTitle());
    }
}



