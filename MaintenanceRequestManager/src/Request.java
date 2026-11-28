/*
 * OWNER: Areen
 * One maintenance request. Must be Serializable so it can be saved.
 */
import java.io.Serializable;

public class Request implements Serializable {

	private static final long serialVersionUID = 1L;

	public static final int HIGH = 1, MEDIUM = 2, LOW = 3;

	private int id;
	private String location;
	private String description;
	private int priority;        // 1 High, 2 Medium, 3 Low
	private String status;       // "Pending" or "Completed"

	public Request(int id, String location, String description, int priority) {
		this.id = id;
		this.location = location;
		this.description = description;
		this.priority = priority;
		this.status = "Pending";
	}

	public int getId() { return id; }
	public String getLocation() { return location; }
	public String getDescription() { return description; }
	public int getPriority() { return priority; }
	public String getStatus() { return status; }

	public boolean isPending() {
		return "Pending".equals(status);
	}

	public void markCompleted() {
		status = "Completed";
	}

	/** Converts 1/2/3 to "High"/"Medium"/"Low". */
	public String priorityName() {
		switch (priority) {
			case HIGH: return "High";
			case MEDIUM: return "Medium";
			case LOW: return "Low";
			default: return "Unknown";
		}
	}

	@Override
	public String toString() {
		return "ID: " + id
				+ " | Location: " + location
				+ " | Description: " + description
				+ " | Priority: " + priorityName()
				+ " | Status: " + status;
	}
}
