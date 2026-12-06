package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;

	// The stored items. The array may be larger than the number of items actually stored.
	private Collectible[] collArr;

	// The number of items actually stored (they are in cells 0 .. count - 1 of collArr)
	private int count;

	public NaiveInventory() {
		collArr = new Collectible[INITIAL_CAPACITY];
		count = 0;
	}

	@Override
	public void collect(Collectible collectible) {
		if (count == collArr.length) {
			// The array is full: move the items, in the same order, into an array twice as long
			Collectible[] biggerArr = new Collectible[collArr.length * 2];
			for (int i = 0; i < count; i++) {
				biggerArr[i] = collArr[i];
			}
			collArr = biggerArr;
		}
		collArr[count] = collectible;
		count++;
	}

	@Override
	public float getTotalWeight() {
		float totalWeight = 0.f;
		for (int i = 0; i < count; i++) {
			totalWeight += collArr[i].getWeight();
		}
		return totalWeight;
	}

	@Override
	public int getCurrentCount() {
		return count;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return collArr;
	}
}
