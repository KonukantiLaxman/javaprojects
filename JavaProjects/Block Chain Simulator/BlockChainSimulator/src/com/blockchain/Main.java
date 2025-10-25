package com.blockchain;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        int difficulty = 4; // increase to make mining slower
        Blockchain blockchain = new Blockchain(difficulty);

        // Create first block
        List<Transaction> txs1 = new ArrayList<>();
        txs1.add(new Transaction("Alice", "Bob", 50.0));
        txs1.add(new Transaction("Bob", "Charlie", 20.5));
        Block block1 = new Block(1, System.currentTimeMillis(), txs1, blockchain.getLatestBlock().getHash());
        blockchain.addBlock(block1);

        // Create second block
        List<Transaction> txs2 = new ArrayList<>();
        txs2.add(new Transaction("Charlie", "Dave", 10.0));
        Block block2 = new Block(2, System.currentTimeMillis(), txs2, blockchain.getLatestBlock().getHash());
        blockchain.addBlock(block2);

        // Print blockchain
        System.out.println("Blockchain:");
        for (Block b : blockchain.getChain()){
            System.out.println(b.toString());
        }

        // Validate
        System.out.println("Is blockchain valid? " + blockchain.isChainValid());

        // Tamper with data
        System.out.println("\n--- Tampering block 1 transaction ---");
        blockchain.getChain().get(1).getTransactions().get(0); // just to show
        // NOTE: We cannot directly set private fields - for tampering demo, replace whole block (simple)
        List<Transaction> malicious = new ArrayList<>();
        malicious.add(new Transaction("Alice", "Bob", 1000000.0)); // changed amount
        Block tampered = new Block(1, blockchain.getChain().get(1).getTimestamp(), malicious, blockchain.getChain().get(0).getHash());
        // replace block without re-mining - simulates tampering
        blockchain.getChain().set(1, tampered);

        System.out.println("Is blockchain valid after tampering? " + blockchain.isChainValid());
    }
}
