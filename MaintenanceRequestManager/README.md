# Campus Maintenance Request Manager

CMPS303 Data Structures term project, Fall 2026 (Qatar University).

A console Java program for campus maintenance requests. You can add a request, search for it by ID, list the pending requests in priority order and process the next one. Everything is saved to a file when you exit and loaded again when the program starts.

## Team

| Member | Student ID | Classes | Job |
|---|---|---|---|
| Fahad Ali | 202315590 | `Heap`, `HeapNode`, `HeapTest` | Priority order: display pending and process next |
| Ahmed | 202410534 | `ChainingHashTable`, `SortedList`, `Node` | Search any request by ID |
| Abdein | (ID) | `SystemData`, `DataStore` | Saving and loading with serialization |
| Areen | (ID) | `Request`, `RequestSystem` | Request data, validation, IDs, connecting the parts |

`MaintenanceManager` (the menu and `main`) is shared by the team.

## How to run (Eclipse)

1. **File > Import > General > Existing Projects into Workspace**.
2. Choose **Select archive file** and pick `MaintenanceRequestManager.zip` (or **Select root directory** and pick the `MaintenanceRequestManager` folder).
3. Click **Finish**.
4. Right-click `MaintenanceManager.java` and choose **Run As > Java Application**.

The data file `requests.dat` is created in the project folder the first time you exit.

To test only the heap, run `HeapTest.java` instead.

## Menu

| Option | What it does |
|---|---|
| 1 | Add a request. Asks for location, description and priority (1 High, 2 Medium, 3 Low). Blank text or a priority outside 1 to 3 is rejected. The new request gets the next ID and status Pending. |
| 2 | Search by ID. Shows the request whether it is Pending or Completed, or says the ID does not exist. |
| 3 | Show pending requests: High first, then Medium, then Low, oldest (smallest ID) first within each priority. Nothing is changed. |
| 4 | Process the next request: the highest priority, oldest pending request becomes Completed. It can still be searched. |
| 5 | Exit and save. If saving fails, it shows an error and asks to retry. |

## Data structures (course Units 9 and 10)

Each request is one object. Two structures point to the same object:

| Structure | Holds | Used for | Cost |
|---|---|---|---|
| Hash table with separate chaining (Unit 10), size 101 | All requests | Search by ID | O(1) average |
| Max-heap (Unit 9) | Pending requests only | Process next / display pending | Insert and remove O(log n), display O(n log n) |

**Heap key:** `(4 - priority) * 1000000 - id`. A bigger key comes out first, so High beats Medium beats Low, and a smaller (older) ID wins within the same priority. IDs are unique, so keys never tie (this works for IDs below 1,000,000).

**Display without changing anything:** `displayInOrder()` copies the heap into a temporary heap and removes from the copy. The real heap is untouched, so the next request to process stays the same.

**Growth:** when the heap array is full, `grow()` copies it into an array twice as big.

When a request is processed, it leaves the heap but stays in the hash table. Because both point to the same object, search shows it as Completed straight away.

No `ArrayList`, `HashMap`, `PriorityQueue` or other built-in collections are used.

## Saving and loading

- `SystemData` holds the hash table, the heap and `nextId` (the next ID to give out).
- **On exit**, `DataStore.saveWithRetry()` writes the whole `SystemData` to `requests.dat` with one `writeObject` call. It says "saved" only if writing really worked. If writing fails, it shows an error and asks to retry.
- **On start**, `DataStore.load()` reads the file back with `readObject`. If there is no file, it starts with an empty system. If the file is damaged, it shows a message and starts empty.
- Because everything is written in one call, the hash table and the heap still share the same request objects after loading. `nextId` is saved too, so IDs never repeat after a restart.
- Every saved class implements `Serializable`. `Heap`, `HeapNode` and `SystemData` also have a fixed `serialVersionUID`, so old files still load after small code changes.
- Saving and loading are both O(n).

## Current status (28 Nov 2026)

All parts are finished and tested together.

| Part | Status |
|---|---|
| Heap (Fahad Ali) | Done. `HeapTest`: all 5 tests pass |
| Saving and loading (Abdein) | Done. Restart, missing file, damaged file and failed save with retry all tested |
| Hash table (Ahmed) | Done. Course code plus `serialVersionUID` and a default table size |
| `Request` and `RequestSystem` (Areen) | Done |

Full program tests passed: every menu option, mixed and equal priorities, searching a completed request, a missing ID, invalid input (blank text, priority 0, 4 or letters, letters as a menu choice), an empty pending list, and saving then restarting with the next ID continuing correctly.
