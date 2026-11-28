/*
 * OWNER: Fahad Ali
 * Unit 9 Heap.java (max-heap). Course code is kept as it is; the only
 * edits are Node -> HeapNode and implements Serializable.
 *
 * YOUR WORK (marked TODO):
 *   1. makeKey      : one int key for priority + ID
 *   2. grow         : bigger array instead of "Heap is full"
 *   3. displayInOrder : print in processing order WITHOUT changing this heap
 */
import java.io.Serializable;

public class Heap <E> implements Serializable {
	private static final long serialVersionUID = 1L;   // version stamp for the saved file
	private HeapNode<E> heapArray[];
	private int size;
	public Heap(int mx)
	{
		size=0;
		heapArray=new HeapNode[mx];
	}
	public boolean isEmpty()
	{
		return size==0;
	}
	public int size()
	{
		return size;
	}

	/*
	 * TODO (Fahad Ali): key that makes the max-heap give
	 *   High before Medium before Low, and smaller ID first inside a priority.
	 *   Plan: (4 - priority) * 1000000 - id
	 */
	public static int makeKey(int priority, int id)
	{
		return (4- priority) * 1000000 -id;
	}

	private void upheap(int i)
	{
		int parent=(i-1)/2;
		HeapNode<E> bottom=heapArray[i];
		while (i>0 && heapArray[parent].key<bottom.key)
		{
			heapArray[i]=heapArray[parent];
			i=parent;
			parent=(parent-1)/2;
		}
		heapArray[i]=bottom;
	}
	public void insert(int k, E d)
	{
		if (size( ) == heapArray.length)
			grow();
		HeapNode<E> newNode=new HeapNode<>(k,d);
		heapArray[size]=newNode;
		upheap(size);
		size++;
	}

	/* TODO (Fahad Ali): copy heapArray into an array twice as big. */
	private void grow()
	{
		HeapNode<E> bigger[] = new HeapNode[heapArray.length * 2];
		for (int i = 0; i < size; i++)
			bigger[i] = heapArray[i];
		heapArray = bigger;
	}

	private boolean hasLeftChild(int i)
	{
		if ((2*i+1)<size)
			return true;
		else
			return false;
	}
	private boolean hasRightChild(int i)
	{
		if ((2*i+2)<size)
			return true;
		else
			return false;
	}
	public void downHeap(int i)
	{
		int largerChild;
		HeapNode<E> top=heapArray[i];
		while (hasLeftChild(i))
		{
			int leftChild=2*i+1;
			largerChild=leftChild;
			if (hasRightChild(i))
			{
				int rightChild=2*i+2;
				if (heapArray[rightChild].key>heapArray[leftChild].key)
					largerChild=rightChild;
			}
			if (top.key>heapArray[largerChild].key)
				break;
			heapArray[i]=heapArray[largerChild];
			i=largerChild;
		}
		heapArray[i]=top;
	}
	public HeapNode<E> removeMax()
	{
		if (isEmpty())
			return null;
		HeapNode<E> tmp=heapArray[0];
		heapArray[0]=heapArray[--size];
		heapArray[size]=null;
		downHeap(0);
		return tmp;
	}
	public HeapNode<E> max()
	{
		if (isEmpty())
			return null;
		return heapArray[0];
	}

	/*
	 * TODO (Fahad Ali): print all items in processing order, but do NOT
	 * change this heap. Idea (like heapSort in Unit 9 Test.java):
	 *   make a new Heap, insert a copy of every node, then removeMax()
	 *   from the copy and display each one.
	 */
	public void displayInOrder()
	{
		Heap<E> temp = new Heap<>(heapArray.length);
		for (int i = 0; i < size; i++)
			temp.insert(heapArray[i].key, heapArray[i].data);
		while (!temp.isEmpty())
			temp.removeMax().display();
	}
}
