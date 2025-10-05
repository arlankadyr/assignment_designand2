package metrics;

public class PerformanceTracker {
    private long comparisons = 0;
    private long swaps = 0;
    private long arrayAccesses = 0;
    private long allocations = 0;

    public void addComparison() { comparisons++; }
    public void addSwap() { swaps++; }
    public void addArrayAccess() { arrayAccesses++; }
    public void addAllocation() { allocations++; }

    public void reset() {
        comparisons = swaps = arrayAccesses = allocations = 0;
    }

    public long getComparisons() { return comparisons; }
    public long getSwaps() { return swaps; }
    public long getArrayAccesses() { return arrayAccesses; }
    public long getAllocations() { return allocations; }

    @Override
    public String toString() {
        return "Comparisons=" + comparisons +
               ", Swaps=" + swaps +
               ", ArrayAccesses=" + arrayAccesses +
               ", Allocations=" + allocations;
    }
}
