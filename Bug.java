package assign;

public class Bug extends Issue{
	public Bug(int id, String title, String description, String severity) {
        super(id, title, description, severity);
    }

    @Override
    public void display() {
        System.out.println("[BUG] " + getTitle() + " | Severity: " + getSeverity() + 
                           " | Status: " + getStatus());
    }
}



