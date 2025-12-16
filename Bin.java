import java.util.ArrayList;
import java.util.List;

public class Bin {
    private int capacity;
    private int used;
    private List<Item> items = new ArrayList<>();

    public Bin(int capacity) {
        this.capacity = capacity;
    }

    public boolean canFit(Item item) {
        return used + item.getWeight() <= capacity;
    }

    public void addItem(Item item) throws BinOverflowException {
        if (!canFit(item)) {
            throw new BinOverflowException("Adding item exceeds bin capacity!");
        }
        items.add(item);
        used += item.getWeight();
    }

    public int getUsed() {
        return used;
    }

    public int getCapacity() {
        return capacity;
    }

    public List<Item> getItems() {
        return items;
    }
}
