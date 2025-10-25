# 🧠 Text Similarity Checker (Plagiarism Detector)

A simple Java-based console application that compares **two text files** and returns their **similarity percentage** using **cosine similarity**.  
Built entirely in **Core Java** — no external libraries or databases required.  

---

## 🚀 Features

- Compare two text files and get a similarity score in percentage.
- Detects plagiarism or content overlap between documents.
- Cleans punctuation and case for accurate comparison.
- Uses cosine similarity on word frequency vectors.
- Runs directly in VS Code or any Java IDE (no dependencies).

---

## 🛠️ Tools & Technologies

| Tool | Purpose |
|------|----------|
| **Java (JDK 17+)** | Core programming language |
| **VS Code / IntelliJ / Eclipse** | IDE for running the program |
| **Java Extension Pack (VS Code)** | Recommended for running Java apps |
| **File I/O, Collections, Math** | Used for reading, processing, and calculating similarity |

---

## 📂 Project Structure

TextSimilarityChecker/
└── src/
└── com/
└── textchecker/
├── FileReaderUtil.java
├── TextSimilarity.java
└── Main.java
├── text1.txt
├── text2.txt
└── README.md




## 🧩 How It Works

1. Reads both text files.
2. Removes punctuation and converts text to lowercase.
3. Splits words and counts frequency.
4. Calculates cosine similarity:
   \[
   \text{similarity} = \frac{A \cdot B}{||A|| \times ||B||} \times 100
   \]
5. Prints similarity percentage.



## OutPut:


![alt text](<Screenshot 2025-10-25 125958.png>)


![alt text](<Screenshot 2025-10-25 130017.png>)

## 🧠 Learning Outcomes

-File reading & text processing in Java

-Word frequency mapping using HashMap

-Cosine similarity implementation

-Console-based user input/output handling

-Clean modular programming with multiple classes