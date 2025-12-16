import java.util.*;

public class FirstFitStrategy implements PackingStrategy {

    @Override
    public List<Bin> pack(List<Item> items, int capacity) throws Exception {
        List<Bin> bins = new ArrayList<>();

        for (Item item : items) {

            // 🔥 If the item cannot fit in a normal bin, create a custom bin
            if (item.getWeight() > capacity) {
                Bin specialBin = new Bin(item.getWeight()); // capacity = item weight
                specialBin.addItem(item);
                bins.add(specialBin);
                continue;
            }

            boolean placed = false;

            for (Bin bin : bins) {
                if (bin.canFit(item)) {
                    bin.addItem(item);
                    placed = true;
                    break;
                }
            }

            if (!placed) {
                Bin newBin = new Bin(capacity);
                newBin.addItem(item);
                bins.add(newBin);
            }
        }

        return bins;
    }
}
