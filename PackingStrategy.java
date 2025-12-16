import java.util.List;

public interface PackingStrategy {
    List<Bin> pack(List<Item> items, int binCapacity) throws Exception;
}
