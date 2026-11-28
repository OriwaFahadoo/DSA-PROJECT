/*
 * OWNER: Abdein
 * Everything saved to the file in ONE writeObject call.
 * The table and the heap point to the SAME Request objects, and
 * serialization keeps them shared after loading.
 */
import java.io.Serializable;

public class SystemData implements Serializable {
	private static final long serialVersionUID = 1L;   // version stamp for the saved file

	public ChainingHashTable<Request> table;   // all requests (Ahmed)
	public Heap<Request> pending;              // pending only (Fahad Ali)
	public int nextId;                         // next ID to give out

	public SystemData() {
		table = new ChainingHashTable<>(101);  // 101 is prime: spreads IDs evenly
		pending = new Heap<>(100);             // grows by itself when full
		nextId = 1;                            // first request gets ID 1
	}
}
