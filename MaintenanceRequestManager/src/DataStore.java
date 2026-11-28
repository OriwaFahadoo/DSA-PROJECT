/*
 * OWNER: Abdein
 * Saving and loading with Java object serialization (binary file).
 */
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Scanner;

public class DataStore {

	public static final String FILE_NAME = "requests.dat";

	/** Loads saved data; returns a new empty SystemData if there is no file. */
	public static SystemData load() {
		File file = new File(FILE_NAME);
		if (!file.exists()) {
			System.out.println("No saved data found. Starting with an empty system.");
			return new SystemData();
		}
		try {
			ObjectInputStream in = new ObjectInputStream(new FileInputStream(file));
			SystemData data = (SystemData) in.readObject();
			in.close();
			System.out.println("Saved data loaded.");
			return data;
		}
		catch (IOException | ClassNotFoundException e) {
			System.out.println("Could not read saved data (" + e.getMessage() + "). Starting with an empty system.");
			return new SystemData();
		}
	}

	/** Writes the data. Returns true only if writing really succeeded. */
	public static boolean save(SystemData data) {
		try {
			ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE_NAME));
			out.writeObject(data);
			out.close();
			return true;
		}
		catch (IOException e) {
			System.out.println("Error: could not save data (" + e.getMessage() + ").");
			return false;
		}
	}

	/**
	 * Called on Exit. Saves; on failure prints an error and asks to retry.
	 * Returns true when saved (program may close), false if the user stops retrying.
	 */
	public static boolean saveWithRetry(SystemData data, Scanner input) {
		while (true) {
			if (save(data)) {
				System.out.println("Data saved successfully. Goodbye.");
				return true;
			}
			System.out.print("Retry saving? (y/n): ");
			String answer = input.nextLine().trim();
			if (answer.equalsIgnoreCase("n")) {
				System.out.println("Data was NOT saved. Returning to the menu.");
				return false;
			}
		}
	}
}
