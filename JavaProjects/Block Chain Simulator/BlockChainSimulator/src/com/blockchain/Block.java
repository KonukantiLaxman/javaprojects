
    package com.blockchain;

import java.security.MessageDigest;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class Block {
    private int index;
    private long timestamp;
    private List<Transaction> transactions;
    private String previousHash;
    private String hash;
    private long nonce = 0;

    public Block(int index, long timestamp, List<Transaction> transactions, String previousHash) {
        this.index = index;
        this.timestamp = timestamp;
        this.transactions = transactions;
        this.previousHash = previousHash;
        this.hash = calculateHash();
    }

    public String calculateHash() {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            StringBuilder sb = new StringBuilder();
            sb.append(index)
              .append(previousHash == null ? "" : previousHash)
              .append(timestamp)
              .append(transactionsToString())
              .append(nonce);

            byte[] hashBytes = digest.digest(sb.toString().getBytes(StandardCharsets.UTF_8));
            StringBuilder hexString = new StringBuilder();
            for (byte b : hashBytes) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private String transactionsToString(){
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < transactions.size(); i++){
            sb.append(transactions.get(i).toString());
            if (i < transactions.size() - 1) sb.append(",");
        }
        sb.append("]");
        return sb.toString();
    }

    public void mineBlock(int difficulty){
        String target = new String(new char[difficulty]).replace('\0', '0');
        while (!hash.substring(0, difficulty).equals(target)) {
            nonce++;
            hash = calculateHash();
        }
        System.out.println("Block mined: " + hash + " (nonce: " + nonce + ")");
    }

    public String getHash(){ return hash; }
    public String getPreviousHash(){ return previousHash; }
    public int getIndex(){ return index; }
    public long getTimestamp(){ return timestamp; }
    public List<Transaction> getTransactions(){ return transactions; }

    @Override
    public String toString(){
        return String.format("{\"index\":%d,\"timestamp\":%d,\"previousHash\":\"%s\",\"hash\":\"%s\",\"nonce\":%d,\"transactions\":%s}",
                index, timestamp, previousHash, hash, nonce, transactionsToString());
    }
}

    

