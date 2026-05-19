# Multithreaded Immigration Analysis

A high-performance, multithreaded implementation of the Merge Sort algorithm in Java, optimized for processing and sorting historical U.S. refugee arrival statistics. By leveraging concurrent programming frameworks, this application analyzes execution times and demonstrates performance differences between single-threaded and multi-threaded sorting methods.

---

## 📌 Project Architecture

Traditional single-threaded merge sort operates with $O(n \log n)$ time complexity. This project optimizes execution time on multi-core processors by utilizing a **Parallel Divide-and-Conquer** approach:

1. **Decomposition:** The dataset is recursively split into sub-arrays.
2. **Concurrency:** Sub-tasks are allocated to available CPU threads using Java's `ForkJoinPool` and `RecursiveAction`. 
3. **Recombination:** Worker threads sort individual sub-arrays in parallel before merging them back into a single, fully ordered dataset.

---

## Features

* **Multithreaded Sorting Core:** Built on Java's `ForkJoinPool` architecture to maximize multi-core CPU utilization.
* **Immigration Dataset Parsing:** Ingests and processes CSV datasets containing historical refugee arrival data (Fiscal Years 1980 to 2023), mapping them to custom `Data` objects.
* **Comparative Benchmarking:** Dynamically calculates median execution times by running 100 simulations of each sorting method to prevent system noise from skewing results.
* **Synchronized Output:** Uses a thread-safe `printLock` object to ensure intermediate sorting steps are printed to the console cleanly during concurrent execution.

---

## Getting Started

### Prerequisites
* **Java Development Kit (JDK) 8** or higher
* The historical dataset: `Refugee Arrivals Fiscal Years 1980 to 2023.csv`

### Installation
1. Clone the repository:
   ```bash
   git clone [https://github.com/your-username/multithreaded_immigration_analysis.git](https://github.com/your-username/multithreaded_immigration_analysis.git)
   ```
2. Navigate to the project root directory:
   ```bash
   cd multithreaded_immigration_analysis
   ```
3. Ensure the CSV file is located in the correct directory. *(Note: You may need to update the absolute file path in `CS389SimeonJauhiainenFinalProject.java` to a relative path so it runs seamlessly on any machine).*

---

## Compilation & Execution

Compile the Java source files from the root of the project:
```bash
javac cs389simeonjauhiainenfinalproject/*.java
```

## Execute the main benchmarking application:
```bash
java cs389simeonjauhiainenfinalproject.CS389SimeonJauhiainenFinalProject
```
