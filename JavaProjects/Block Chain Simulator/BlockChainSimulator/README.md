# ⛓️ Blockchain Simulator

A simple **Blockchain Simulator** built using **Core Java** to demonstrate how blockchain technology works internally — including blocks, hashes, and chain validation.  

This project shows how each block is linked using cryptographic hashing (`SHA-256`), and how tampering with one block affects the entire chain’s integrity.

---

## 🚀 Features

- Creates a chain of blocks connected via cryptographic hashes.
- Each block stores data, a timestamp, and its own hash.
- Simulates **mining** by finding hashes with difficulty (proof of work).
- Validates the blockchain integrity.
- Console-based — no external dependencies or frameworks.

---

## 🛠️ Tools & Technologies

| Tool | Purpose |
|------|----------|
| **Java (JDK 17+)** | Core language |
| **VS Code / IntelliJ / Eclipse** | IDE for running the project |
| **Java Extension Pack** | Recommended for VS Code users |
| **`java.security.MessageDigest`** | Used for SHA-256 hashing |

---

## 📂 Project Structure

BlockchainSimulator/
└── src/
└── com/
└── blockchain/
├── Block.java
├── Blockchain.java
└── Main.java
├── README.md


---

## 🧩 How It Works

1. Each **Block** contains:
   - Index / ID  
   - Timestamp  
   - Data (any string message)  
   - Previous block’s hash  
   - Its own hash  

2. The hash is generated using **SHA-256**:
   ```java
   MessageDigest digest = MessageDigest.getInstance("SHA-256");
   byte[] hash = digest.digest(input.getBytes("UTF-8"));

3.A new block’s hash depends on the previous block’s hash, creating a secure link.

4.The Blockchain class validates all links — if any block is modified, the chain becomes invalid.

---
## 📘Output:

⛓️ Blockchain Simulator
--------------------------
Mining block 1...
Block mined! Hash: 000a1fbd0b9d23b34d15e2fcb9f6b5a0f...

Mining block 2...
Block mined! Hash: 000c89f6a3bd213d45a5cc2a5f1d2a99...

Mining block 3...
Block mined! Hash: 000f231bfcddf1f4c1a22f8df1f11a6b...

Blockchain valid? true
--------------------------
Block 1 data: "First transaction"
Block 2 data: "Second transaction"
Block 3 data: "Third transaction"


![alt text](<Screenshot 2025-10-15 112118.png>)

## 🧠 Learning Outcomes

-Understanding how blockchain links data via hashes.

-Implementation of SHA-256 cryptographic hashing.

-Basics of proof-of-work (mining difficulty).

-Object-oriented programming and modular Java design.

-Chain validation and integrity checking.

## 📦 Future Enhancements

-Add wallet and transaction objects.

-Implement network simulation between nodes.

-Store the blockchain in files (persistent storage).

-Add a GUI using JavaFX for visualization.