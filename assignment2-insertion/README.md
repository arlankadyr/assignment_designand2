# 🧩 Assignment 2 — Performance Analysis of Sorting Algorithms

**Authors:** Arlan Kadyr, Talgat Sailaubekov  
**Course:** Design and Analysis of Algorithms  
**Institution:** Astana IT University  
**Date:** October 2025

---

## 📖 Project Overview

This project analyzes and compares the performance of two classical sorting algorithms:
- **Insertion Sort**
- **Selection Sort**

The analysis focuses on their **execution time**, **number of comparisons**, **number of swaps**, and **array accesses** across different input types and sizes.

Both algorithms were implemented in Java and tested under identical conditions using a custom-built `PerformanceTracker` class.

---

## ⚙️ Features and Structure

### 🗂️ Folder Structure
assignment2-insertion/
├── src/
│ ├── main/java/
│ │ ├── algorithms/
│ │ │ ├── InsertionSort.java
│ │ │ └── SelectionSort.java
│ │ ├── metrics/PerformanceTracker.java
│ │ └── cli/BenchmarkRunner.java
│ └── test/java/
│ └── algorithms/
│ ├── InsertionSortTest.java
│ └── SelectionSortTest.java
├── docs/
| ├── insertion_time_vs_n.png\
│ ├── daa_assik2.pdf
│ ├── comparing-report.pdf
│ └── performance-plots/
│ ├── insertion_time_vs_n.png
├── pom.xml
└── README.md

---

## 🧪 Experimental Setup

The algorithms were tested on arrays of sizes:
n = 100, 1000, 5000

Each algorithm was evaluated using four types of input data:
- 🌀 **Random** — arbitrary order of elements
- 📈 **Sorted** — ascending order
- 🔁 **Reversed** — descending order
- ⚡ **Nearly-sorted** — mostly ordered with minor random swaps

Performance metrics recorded:
- Execution time (ms)
- Comparisons
- Swaps
- Array accesses

All results were exported to CSV and visualized as performance plots.

---

## 📊 Results Summary

| Data Type      | Insertion Sort (ms) | Selection Sort (ms) | Winner        |
|----------------|--------------------:|--------------------:|----------------|
| Random         | 11.2               | 520                 | Insertion Sort |
| Sorted         | 0.04               | 0.2                 | Insertion Sort |
| Reversed       | 9.8                | 520                 | Insertion Sort |
| Nearly-sorted  | 0.18               | 15                  | Insertion Sort |

### Key Insights:
- **Insertion Sort** adapts to input order and performs efficiently on nearly sorted data.
- **Selection Sort** performs a constant number of comparisons but is slower overall.
- Both algorithms exhibit quadratic time complexity ($O(n^2)$) on large datasets.

---

## 📈 Graphs and Visualization

Performance plots are stored in:docs/performance-plots/

- `insertion_time_vs_n.png` — Insertion Sort performance


Each graph shows execution time growth as the input size increases.

---

## 🧠 Conclusion

- **Insertion Sort** — efficient for small and nearly sorted datasets.
- **Selection Sort** — predictable but generally slower due to constant comparisons.
- Both algorithms are educational examples illustrating $O(n^2)$ behavior.

---


