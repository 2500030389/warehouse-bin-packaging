import java.util.ArrayList;
import java.util.List;

public class BestFitStrategy implements PackingStrategy {

    @Override
    public List<Bin> pack(List<Item> items, int binCapacity) throws ItemTooLargeException {

        List<Bin> bins = new ArrayList<>();

        for (Item item : items) {

            if (item.getWeight() > binCapacity) {
                throw new ItemTooLargeException(item.getName() + " is too heavy!");
            }

            Bin bestBin = null;
            int minSpaceLeft = Integer.MAX_VALUE;

            for (Bin bin : bins) {
                int spaceLeft = bin.getCapacity() - bin.getUsed();
                if (bin.canFit(item) && spaceLeft - item.getWeight() < minSpaceLeft) {
                    bestBin = bin;
                    minSpaceLeft = spaceLeft - item.getWeight();
                }
            }

            if (bestBin == null) {
                Bin newBin = new Bin(binCapacity);
                try { newBin.addItem(item); } catch (Exception e) {}
                bins.add(newBin);
            } else {
                try { bestBin.addItem(item); } catch (Exception e) {}
            }
        }

        return bins;
    }
}
