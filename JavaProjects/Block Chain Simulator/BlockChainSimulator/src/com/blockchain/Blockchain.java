package com.blockchain;

import java.util.ArrayList;
import java.util.List;

public class Blockchain {
    private List<Block> chain;
    private int difficulty;

    public Blockchain(int difficulty) {
        this.difficulty = difficulty;
        this.chain = new ArrayList<>();
        // create genesis block
        List<Transaction> genesisTx = new ArrayList<>();
        genesisTx.add(new Transaction("genesis", "network", 0.0));
        Block genesis = new Block(0, System.currentTimeMillis(), genesisTx, "0");
        genesis.mineBlock(difficulty);
        chain.add(genesis);
    }

    public Block getLatestBlock() {
        return chain.get(chain.size() - 1);
    }

    public void addBlock(Block newBlock) {
        newBlock = new Block(newBlock.getIndex(), newBlock.getTimestamp(), newBlock.getTransactions(), getLatestBlock().getHash());
        newBlock.mineBlock(difficulty);
        chain.add(newBlock);
    }

    public boolean isChainValid() {
        for (int i = 1; i < chain.size(); i++) {
            Block current = chain.get(i);
            Block previous = chain.get(i - 1);

            // Verify current hash
            if (!current.getHash().equals(current.calculateHash())) {
                System.out.println("Current hash not equal at index " + i);
                return false;
            }

            // Verify previous hash link
            if (!current.getPreviousHash().equals(previous.getHash())) {
                System.out.println("Previous hash not equal at index " + i);
                return false;
            }

            // Verify difficulty
            String target = new String(new char[difficulty]).replace('\0', '0');
            if (!current.getHash().substring(0, difficulty).equals(target)) {
                System.out.println("Block at index " + i + " not properly mined.");
                return false;
            }
        }
        return true;
    }

    public List<Block> getChain() {
        return chain;
    }
}
