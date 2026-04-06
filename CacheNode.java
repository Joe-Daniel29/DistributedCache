import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class CacheNode<K, V> {
    private final String nodeId;
    private final int capacity;
    private final Map<K, V> store;
    private final EvictionPolicy<K> evictionPolicy;

    public CacheNode(String nodeId, int capacity, EvictionPolicy<K> evictionPolicy) {
        this.nodeId = nodeId;
        this.capacity = capacity;
        this.store = new ConcurrentHashMap<>();
        this.evictionPolicy = evictionPolicy;
    }

    public synchronized V get(K key) {
        V value = store.get(key);
        if (value != null) {
            evictionPolicy.onAccess(key);
        }
        return value;
    }

    public synchronized void put(K key, V value) {
        if (!store.containsKey(key)) {
            if (store.size() >= capacity) {
                K evictedKey = evictionPolicy.evict();
                if (evictedKey != null) {
                    store.remove(evictedKey);
                    System.out.println("[Node " + nodeId + "] Evicting key: " + evictedKey);
                }
            }
        }
        store.put(key, value);
        evictionPolicy.onPut(key);
    }

    public synchronized void remove(K key) {
        store.remove(key);
        evictionPolicy.onRemove(key);
    }

    public String getNodeId() {
        return nodeId;
    }
}
