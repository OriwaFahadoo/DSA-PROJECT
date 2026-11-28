public class HeapTest {
	public static void main(String arg[])
	{
		// Test 1: grow (start with capacity 2, insert 5)
		Heap<String> h1 = new Heap<>(2);
		for (int i = 1; i <= 5; i++)
			h1.insert(i, "item " + i);
		System.out.println("Test 1 size (expect 5): " + h1.size());

		// Test 2: mixed priorities (1=High, 2=Medium, 3=Low)
		Heap<String> h = new Heap<>(10);
		h.insert(Heap.makeKey(1, 3), "High #3");
		h.insert(Heap.makeKey(3, 1), "Low #1");
		h.insert(Heap.makeKey(1, 2), "High #2");
		h.insert(Heap.makeKey(2, 4), "Medium #4");
		System.out.println("Test 2 display (expect #2, #3, #4, #1):");
		h.displayInOrder();

		// Test 3: display does not change the heap
		System.out.println("Test 3 display again (expect same order):");
		h.displayInOrder();
		System.out.println("Test 3 size (expect 4): " + h.size());

		// Test 4: removeMax gives the next request
		System.out.println("Test 4 removeMax (expect High #2): " + h.removeMax().data);
		System.out.println("Test 4 next (expect High #3): " + h.max().data);

		// Test 5: empty heap
		Heap<String> empty = new Heap<>(5);
		System.out.println("Test 5 removeMax on empty (expect null): " + empty.removeMax());
	}
}