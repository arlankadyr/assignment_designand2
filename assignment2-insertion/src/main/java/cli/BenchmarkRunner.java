package cli;

import algorithms.InsertionSort;
import metrics.PerformanceTracker;

import java.util.Random;
import java.io.FileWriter;
import java.io.IOException;

public class BenchmarkRunner {

    private static int[] generateArray(int n, String type) {
        int[] arr = new int[n];
        Random rand = new Random();

        switch (type) {
            case "random":
                for (int i = 0; i < n; i++) arr[i] = rand.nextInt(100000);
                break;
            case "sorted":
                for (int i = 0; i < n; i++) arr[i] = i;
                break;
            case "reversed":
                for (int i = 0; i < n; i++) arr[i] = n - i;
                break;
            case "nearly-sorted":
                for (int i = 0; i < n; i++) arr[i] = i;
                for (int i = 0; i < n / 100; i++) {
                    int a = rand.nextInt(n);
                    int b = rand.nextInt(n);
                    int tmp = arr[a];
                    arr[a] = arr[b];
                    arr[b] = tmp;
                }
                break;
        }
        return arr;
    }

    public static void main(String[] args) {
        int[] sizes = {100, 1000, 5000};
        String[] types = {"random", "sorted", "reversed", "nearly-sorted"};

        try (FileWriter writer = new FileWriter("docs/performance-plots/insertion_results.csv")) {
            writer.write("n,type,time_ms,comparisons,swaps,arrayAccesses,allocations\n");

            for (int n : sizes) {
                for (String type : types) {
                    int[] arr = generateArray(n, type);
                    PerformanceTracker tracker = new PerformanceTracker();
                    InsertionSort sorter = new InsertionSort(tracker);

                    long start = System.nanoTime();
                    sorter.sort(arr);
                    long end = System.nanoTime();

                    double timeMs = (end - start) / 1e6;

                    writer.write(String.format("%d,%s,%.3f,%d,%d,%d,%d\n",
                            n, type, timeMs,
                            tracker.getComparisons(),
                            tracker.getSwaps(),
                            tracker.getArrayAccesses(),
                            tracker.getAllocations()));

                    System.out.printf(
                            "n=%d, type=%s, time=%.3f ms, %s%n",
                            n, type, timeMs, tracker.toString());
                }
            }
            System.out.println("\n✅ Results saved to docs/performance-plots/insertion_results.csv");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
