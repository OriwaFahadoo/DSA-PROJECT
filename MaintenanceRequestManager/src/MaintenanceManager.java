/*
 * CMPS303 Term Project - Campus Maintenance Request Manager
 * Team members:
 *   Fahad Ali  - 202315590
 *   Abdein     - (ID)
 *   Ahmed      - 202410534
 *   Areen      - (ID)
 *
 * Main class. This is only the console menu: it reads input, calls
 * RequestSystem, and prints results. It is shared by the team and is
 * NOT anyone's work item. All the real work is in the other classes.
 */
import java.util.Scanner;

public class MaintenanceManager {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		SystemData data = DataStore.load();             // Abdein
		RequestSystem system = new RequestSystem(data); // Areen

		int choice = 0;
		while (choice != 5) {
			System.out.println();
			System.out.println("1- Add a new maintenance request.");
			System.out.println("2- Search for a request by ID.");
			System.out.println("3- Display pending requests in priority order.");
			System.out.println("4- Process the next request.");
			System.out.println("5- Exit.");
			choice = readInt(input, "Enter your choice: ");

			if (choice == 1) {
				System.out.print("Location: ");
				String location = input.nextLine();
				System.out.print("Description: ");
				String description = input.nextLine();
				int priority = readInt(input, "Priority (1=High, 2=Medium, 3=Low): ");
				String error = RequestSystem.validate(location, description, priority);
				if (error != null)
					System.out.println(error);
				else {
					int id = system.addRequest(location, description, priority);
					System.out.println("Request added with ID " + id + ".");
				}
			}
			else if (choice == 2) {
				int id = readInt(input, "Request ID: ");
				Request r = system.search(id);
				if (r == null)
					System.out.println("No request with ID " + id + ".");
				else
					System.out.println(r);
			}
			else if (choice == 3) {
				if (system.pendingCount() == 0)
					System.out.println("No pending requests.");
				else
					system.displayPending();
			}
			else if (choice == 4) {
				Request r = system.processNext();
				if (r == null)
					System.out.println("No pending requests.");
				else
					System.out.println("Processed: " + r);
			}
			else if (choice == 5) {
				if (!DataStore.saveWithRetry(data, input))
					choice = 0;   // user gave up retrying: stay in the menu
			}
			else
				System.out.println("Invalid choice. Please enter 1 to 5.");
		}
	}

	/** Reads a whole number, asking again on bad input. */
	private static int readInt(Scanner input, String prompt) {
		while (true) {
			System.out.print(prompt);
			String line = input.nextLine().trim();
			try {
				return Integer.parseInt(line);
			} catch (NumberFormatException e) {
				System.out.println("Please enter a whole number.");
			}
		}
	}
}
