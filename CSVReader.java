import java.io.*;
import java.util.*;

public class CSVReader {

    public static List<Item> readItems(String filePath) throws Exception {

        List<Item> items = new ArrayList<>();

        BufferedReader br = new BufferedReader(new FileReader(filePath
        ));

        String line = br.readLine(); // skip header

        while ((line = br.readLine()) != null) {
            String[] data = line.split(",");
            String name = data[0].trim();
            int weight = Integer.parseInt(data[1].trim());
            items.add(new Item(name, weight));
        }

        br.close();
        return items;
    }
}