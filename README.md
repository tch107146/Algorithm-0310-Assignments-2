# Assignment 2: Huffman Coding

本專案為國立澎湖科技大學資訊工程學系「演算法」課程之第二次程式作業，主要實作並分析**霍夫曼編碼（Huffman Coding）**。

## 📝 專案說明

Huffman Coding 是一種用於無損資料壓縮的貪婪演算法（Greedy Algorithm）。其核心概念是賦予出現頻率較高的字元較短的編碼，並給予頻率較低的字元較長的編碼，藉此縮減整體的資料儲存空間。

本程式使用 Java 內建的 `PriorityQueue` (Min-Heap) 來實作建樹過程：每次取出兩個頻率最小的節點進行合併，直到建構出一棵完整的二元樹。整體的演算法時間複雜度為 $O(n \log n)$。

## 📂 檔案結構

* `HuffmanCoding.java`: 霍夫曼編碼演算法核心程式碼。
* `Algorithm-0310-Assignments-2.tex`: IEEE 格式的實驗觀察報告原始碼。
* `screenshot_hw2.png`: 程式執行之終端機輸出截圖。

## 🚀 如何執行

請確保你的環境中已安裝 Java Development Kit (JDK)。

1. **編譯程式碼**：
   ```bash
   Algorithm_0310_Assignments_2.java

2. **執行程式**
   ```bash
   java Algorithm_0310_Assignments_2

## 📊 預期輸出

程式將針對教材提供的 6 個字元與其頻率建構二元樹，並遞迴印出每組字元的 Huffman 編碼：

Generated Huffman Codes:

F : 0

C : 100

D : 101

A : 1100

B : 1101

E : 111


Time Complexity Analysis:

- Extracting min/second min and inserting back takes O(log n) per operation.

- Total Time Complexity: O(n log n)