import java.util.*;
public class Main {

    public static void main(String[] args) throws Exception {

        // Read CSV file
        List<Item> items = CSVReader.readItems("items.csv");

        // Choose packing strategy
        PackingStrategy strategy;

        if (args.length > 0 && args[0].equalsIgnoreCase("bestfit")) {
            strategy = new BestFitStrategy();
        } else {
            strategy = new FirstFitStrategy();
        }
        int binCapacity = 100;

        // Run packing
        List<Bin> bins = strategy.pack(items, binCapacity);

        // Output reports
        ReportGenerator.exportPackingPlan(bins);
        ReportGenerator.exportUtilization(bins);

        System.out.println("Packing Completed! Output generated:");
        System.out.println("→ packing_plan.txt");
        System.out.println("→ utilization.csv");
    }
}
