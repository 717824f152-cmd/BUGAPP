package assign;

public class Task extends Issue {
	public Task(int id, String title, String description, String severity) {
        super(id, title, description, severity);
    }

    @Override
    public void display() {
        System.out.println("[TASK] " + getTitle() + " | Status: " + getStatus());
    }
}



