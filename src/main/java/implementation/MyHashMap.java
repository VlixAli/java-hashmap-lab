package implementation;

import java.util.Objects;

public class MyHashMap<K, V> {
    private static final int DEFAULT_CAPACITY = 16;
    private static final float DEFAULT_LOAD_FACTOR = 0.75F;
    private int size = 0;
    private MyNode<K, V>[] nodes = new MyNode[16];
    private int resizeThreshold;

    public MyHashMap() {
        this.resizeThreshold = (int)((float)this.nodes.length * 0.75F);
    }

    public V put(K key, V value) {
        int spreadHash = this.hashSpread(key);
        int bucketIndex = this.calculateBucketIndex(spreadHash);

        MyNode<K, V> currentNode;
        for(currentNode = this.nodes[bucketIndex]; currentNode != null; currentNode = currentNode.next) {
            if (currentNode.hash == spreadHash && Objects.equals(currentNode.key, key)) {
                V previousValue = currentNode.value;
                currentNode.value = value;
                return previousValue;
            }

            if (currentNode.next == null) {
                break;
            }
        }

        MyNode<K, V> newNode = new MyNode<K, V>(key, value, spreadHash, (MyNode)null);
        if (currentNode == null) {
            this.nodes[bucketIndex] = newNode;
        } else {
            currentNode.next = newNode;
        }

        ++this.size;
        return null;
    }

    public int getSize() {
        return this.size;
    }

    private int hashSpread(K key) {
        if (key == null) {
            return 0;
        } else {
            int hashCode = key.hashCode();
            return hashCode ^ hashCode >>> 16;
        }
    }

    private int calculateBucketIndex(int hashCode) {
        return (this.nodes.length - 1) & hashCode;
    }

    private static class MyNode<K, V> {
        final K key;
        final int hash;
        V value;
        MyNode<K, V> next;

        public MyNode(K key, V value, int hash, MyNode<K, V> next) {
            this.key = key;
            this.value = value;
            this.hash = hash;
            this.next = next;
        }
    }
}
