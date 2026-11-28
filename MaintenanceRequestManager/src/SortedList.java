/*
 * OWNER: Ahmed
 * Unit 10 SortedList.java. Only change: implements Serializable.
 * One SortedList = one chain (bucket) of the hash table.
 */
import java.io.Serializable;

public class SortedList <E> implements Serializable {
	private static final long serialVersionUID = 1L;
	private Node<E> head=null;

	public void insert(int k,E d)
	{
		Node<E> previous = null;
		Node<E> current = head;
		while(current != null && k > current.key)
		{
			previous = current;
			current = current.next;
		}
		if(previous==null)
			head = new Node(k,d,head);
		else
			previous.next = new Node(k,d,current);
	}

	public E find(int k)
	{
		Node<E> current=head;
		while (current!=null && current.key<=k)
		{
			if (current.key==k)
				return current.data;
			current=current.next;
		}
		return null;
	}

	public void delete(int k)
	{
		if (head!=null)
			if (head.key==k)
				head=head.next;
			else
			{
				Node<E> previous = null;
				Node<E> current = head;
				while(current != null && k != current.key)
				{
					previous = current;
					current = current.next;
				}
				if (current!=null)
					previous.next = current.next;
			}
	}
	public void displayList()
	{
		Node<E> current=head;
		while (current!=null)
		{
			current.display();
			current=current.next;
		}
	}
}
