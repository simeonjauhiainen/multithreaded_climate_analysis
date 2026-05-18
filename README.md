# multithreaded_immigration_analysis
A high-performance, multithreaded implementation of the Merge Sort algorithm in Java, optimized for processing and sorting large-scale climate datasets. By leveraging concurrent programming frameworks, this application demonstrates significant performance speedups over standard single-threaded sorting methods when handling millions of environmental data points.

---

## Project Architecture

Traditional single-threaded merge sort operates with $O(n \log n)$ time complexity. This project optimizes execution time on multi-core processors by utilizing a **Parallel Divide-and-Conquer** approach:

1. **Decomposition:** The dataset is recursively split into sub-arrays.
2. **Concurrency:** Sub-tasks are allocated to available CPU threads using Java's `ForkJoinPool` and `RecursiveAction`. A structural threshold prevents thread-creation overhead from reducing efficiency on small sub-arrays.
3. **Recombination:** Worker threads sort individual sub-arrays in parallel before merging them back into a single, fully ordered dataset.

---

## Features

* **Multithreaded Sorting Core:** Built on Java's `ForkJoinPool` architecture to maximize multi-core CPU utilization.
* **Climate Dataset Parsing:** Ingests and processes large CSV datasets containing historical global temperature logs, dates, and regional codes.
* **Comparative Benchmarking:** Dynamically calculates and displays performance metrics, execution times, and speedup ratios comparing Single-Threaded vs. Multi-Threaded sorting.
* **Configurable Thread Thresholds:** Allows fine-tuning of the recursive threshold to find the optimal balance between task grain-size and threading overhead.

---

## Getting Started

### Prerequisites
* **Java Development Kit (JDK) 11** or higher
* A large climate dataset (e.g., historical global land temperature data in CSV format)

### Installation
1. Clone the repository:
   ```bash
   git clone [https://github.com/your-username/parallel-climate-sorter.git](https://github.com/your-username/parallel-climate-sorter.git)
   ```

2. Navigate to the project root directory:
  ```bash
  cd parallel-climate-sorter
  ```

