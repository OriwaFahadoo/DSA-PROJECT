/*
 * OWNER: Ahmed
 * Unit 10 ChainingHashTable.java. Only change: implements Serializable.
 * Holds ALL requests (pending and completed), key = request ID.
 *
 * YOUR WORK: choose the table size (a prime, e.g. 101) in SystemData,
 * test insert/find, and explain chaining vs linear probing vs BST.
 */
import java.io.Serializable;

public class ChainingHashTable<E> implements Serializable
{
	private static final long serialVersionUID = 1L;
	private SortedList hashArray[];
	private static final int defaultTableSize = 167; //A prime table size.
	public ChainingHashTable(int size)
	{
		hashArray = new SortedList[size];
		for(int j=0; j<hashArray.length; j++)
			hashArray[j] = new SortedList();
	}
	public ChainingHashTable() {
		this(defaultTableSize);
	}
	public int hashFunc(int key)
	{
		return key % hashArray.length;
	}

	public void insert(int k, E d)
	{
		int hashVal = hashFunc(k);
		hashArray[hashVal].insert(k,d);
	}

	public void delete(int k)
	{
		int hashVal = hashFunc(k);
		hashArray[hashVal].delete(k);
	}

	public E find(int k)
	{
		int hashVal = hashFunc(k);
		E d = (E) hashArray[hashVal].find(k);
		return d;
	}

	public void displayTable()
	{
		for(int j=0; j<hashArray.length; j++)
			hashArray[j].displayList();
	}
}
