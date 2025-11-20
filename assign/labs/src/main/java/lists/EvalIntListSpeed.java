package lists;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import java.io.FileWriter;
import java.io.IOException;

record GraphDataResultSet(
        List<Integer> xValues,
        Map<String, List<Double>> results
) {}

public class EvalIntListSpeed {
    static final int initial_n = 1000;
    static final int n_step = 500;
    static final int n_max = 10000;
    static final int trials = 5000;

    static long time_n_appends(IntList list, int n) {
        long start = System.currentTimeMillis();
        for (int i = 0; i < n; i++) {
            list.append(i);
        }
        long end = System.currentTimeMillis();
        return end - start;
    }

    public static void main(String[] args) {

        List<Supplier<IntList>> listMakers = new ArrayList<>();
//        listMakers.add(IntArrayList::new);
//        listMakers.add(IntLinkedList::new);
//        listMakers.add(() -> new GenIntListWrapper(new GenericLinkedListRecord<>()));
        listMakers.add(EfficientIntArrayList::new);
        listMakers.add(EfficientIntLinkedList::new);
        listMakers.add(() -> new GenIntListWrapper(new GenericLinkedList<>()));
        listMakers.add(() -> new GenIntListWrapper(new GenericArrayList<>()));

        List<Integer> xValues = new ArrayList<>();
        for (int n = initial_n; n <= n_max; n += n_step) {
            xValues.add(n);
        }
        Map<String, List<Double>> results = new HashMap<>();
        for (Supplier<IntList> listMaker : listMakers) {
            String seriesName = getListName(listMaker.get());

            List<Double> series = new ArrayList<>();
            System.out.println("List Name: " + seriesName);
            for (int n : xValues) {
                double totalTime =0;

                for (int trial =0; trial < trials; trial++){
                    totalTime += time_n_appends(listMaker.get(), n);
                }
                double averageTime = totalTime/trials;
                series.add(averageTime);
                System.out.println("n = " + n + " Average time: " + averageTime + "ms");
            }
            results.put(seriesName, series);
        }
        writeResultsToCSV(xValues, results);
    }

    private static void writeResultsToCSV(List<Integer> xValues, Map<String, List<Double>> results){
        try (FileWriter csvWriter = new FileWriter("C:/Users/denis/Documents/QMUL Comp Sci Year 3/ECS658U Further OOP/labs/GraphData.csv")) {
            csvWriter.append("xValues");
            for (String listType : results.keySet()) {
                csvWriter.append(",").append(listType);
            }
            csvWriter.append("\n");

            for (int i = 0; i < xValues.size(); i++) {
                csvWriter.append(String.valueOf(xValues.get(i)));
                for (String listType : results.keySet()) {
                    csvWriter.append(",").append(String.valueOf(results.get(listType).get(i)));
                }
                csvWriter.append("\n");
            }

            System.out.println("CSV file created successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static String getListName(IntList list){
        if (list instanceof GenIntListWrapper){
            GenericList<?> innerList = ((GenIntListWrapper)list).getWrappedList();
            return innerList.getClass().getSimpleName();
        }
        return list.getClass().getSimpleName();
    }
}
