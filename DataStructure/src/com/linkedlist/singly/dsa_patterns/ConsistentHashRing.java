package com.linkedlist.singly.dsa_patterns;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;

public class ConsistentHashRing {

    private Map<Integer, String> ring = new HashMap<>();
    private TreeSet<Integer> sortedKeys = new TreeSet<>();

    private int replicas;

    public ConsistentHashRing(int replicas) {
        this.replicas = replicas;
    }

    private int getHash(String value) {
        return value.hashCode();
    }

    public void addNode(String node) {
        for (int i = 0; i < replicas; i++) {
            int replicaKey = getHash(node + "_" + i);

            ring.put(replicaKey, node);
            sortedKeys.add(replicaKey);
        }
    }

    public void removeNode(String node) {
        for (int i = 0; i < replicas; ++i) {
            int replicaKey = getHash(node + "_" + i);
            ring.remove(replicaKey, node);
            sortedKeys.remove(replicaKey);
        }
    }

    public String getNode(String key) {
        if (ring.isEmpty()) {
            return "";
        }

        int hashValue = getHash(key);
        Integer it = sortedKeys.ceiling(hashValue);
        if (it == null) {
            it = sortedKeys.first();
        }
        return ring.get(it);
    }

    public static void main(String[] args) {
        ConsistentHashRing consistentHashRing = new ConsistentHashRing(3);
        consistentHashRing.addNode("Node_A");
        consistentHashRing.addNode("Node_B");
        consistentHashRing.addNode("Node_C");

        String key = "second_key";
        String node = consistentHashRing.getNode(key);
        System.out.println("The key:" + key + "  " + "is mapped to node:" + node);
    }
}
