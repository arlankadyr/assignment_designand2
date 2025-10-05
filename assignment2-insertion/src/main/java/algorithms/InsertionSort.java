package algorithms;

import metrics.PerformanceTracker;

public class InsertionSort {
    private final PerformanceTracker tracker;

    public InsertionSort(PerformanceTracker tracker) {
        this.tracker = tracker;
    }

    public void sort(int[] arr) {
        int n = arr.length;

        for (int i = 1; i < n; i++) {
            int key = arr[i];
            tracker.addArrayAccess();
            int j = i - 1;

            while (j >= 0) {
                tracker.addComparison();
                tracker.addArrayAccess();
                if (arr[j] > key) {
                    arr[j + 1] = arr[j];
                    tracker.addSwap();
                    tracker.addArrayAccess();
                    j--;
                } else break;
            }
            arr[j + 1] = key;
            tracker.addArrayAccess();
        }
    }
}
