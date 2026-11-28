/*
 * OWNER: Ahmed
 * Unit 10 Node.java. Only change: implements Serializable.
 */
import java.io.Serializable;

public class Node<E> implements Serializable {
	private static final long serialVersionUID = 1L;
	int key;
	E data;
	Node next;
	public Node(int k, E d,Node<E> n)
	{
		key=k;
		data=d;
		next=n;
	}
	public void display()
	{
		System.out.print(key+":");
		System.out.println(data);
	}
}
