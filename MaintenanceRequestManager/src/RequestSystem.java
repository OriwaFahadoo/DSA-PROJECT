/*
 * OWNER: Areen
 * Connects the hash table, the heap and the ID counter.
 */

public class RequestSystem {

	private SystemData data;

	public RequestSystem(SystemData data) {
		this.data = data;
	}

	/** Returns an error message, or null if the input is valid. */
	public static String validate(String location, String description, int priority) {
		if (location == null || location.trim().isEmpty())
			return "Location cannot be blank.";
		if (description == null || description.trim().isEmpty())
			return "Description cannot be blank.";
		if (priority < 1 || priority > 3)
			return "Priority must be 1, 2 or 3.";
		return null;
	}

	/** Creates a request with the next ID, stores it in both structures, returns the ID. */
	public int addRequest(String location, String description, int priority) {
		int id = data.nextId++;
		Request r = new Request(id, location.trim(), description.trim(), priority);
		data.table.insert(id, r);
		data.pending.insert(Heap.makeKey(priority, id), r);
		return id;
	}

	/** Pending or completed. Changes nothing. */
	public Request search(int id) {
		return data.table.find(id);
	}

	/** Changes nothing. */
	public void displayPending() {
		data.pending.displayInOrder();
	}

	/** Removes the next request from the heap and marks it Completed. */
	public Request processNext() {
		HeapNode<Request> n = data.pending.removeMax();
		if (n == null)
			return null;
		n.data.markCompleted();
		return n.data;
	}

	public int pendingCount() {
		return data.pending.size();
	}
}
