/*
 * OWNER: Fahad Ali
 * Unit 9 Node.java, renamed to HeapNode (Unit 10 also has a Node class).
 * Changes: implements Serializable + serialVersionUID so it can be saved.
 */
import java.io.Serializable;

public class HeapNode<E> implements Serializable {
	private static final long serialVersionUID = 1L;   // version stamp for the saved file
	int key;
	E data;
	public HeapNode(int k, E d)
	{
		key=k;
		data=d;
	}
	public void display()
	{
		System.out.println(data);
	}
}
