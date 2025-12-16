import java.io.*;
import java.util.*;

public class ReportGenerator {

    public static void exportPackingPlan(List<Bin> bins) throws Exception {

        PrintWriter pw = new PrintWriter("packing_plan.txt");

        int binNum = 1;
        for (Bin bin : bins) {
            pw.print("Bin " + binNum + ": ");
            for (Item item : bin.getItems()) {
                pw.print(item + ", ");
            }
            pw.println();
            binNum++;
        }

        pw.close();
    }

    public static void exportUtilization(List<Bin> bins) throws Exception {

        PrintWriter pw = new PrintWriter("utilization.csv");
        pw.println("Bin,Used,Capacity,Utilization%");

        int binNum = 1;

        for (Bin bin : bins) {
            double util = (bin.getUsed() * 100.0) / bin.getCapacity();
            pw.println(binNum + "," + bin.getUsed() + "," + bin.getCapacity() + "," + util);
            binNum++;
        }

        pw.close();
    }
}
