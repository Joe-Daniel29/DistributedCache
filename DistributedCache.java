public class DistributedCache<K, V> {
    private final DistributionStrategy<K, V> distributionStrategy;
    private final Database<K, V> database;

    public DistributedCache(DistributionStrategy<K, V> distributionStrategy, Database<K, V> database) {
        this.distributionStrategy = distributionStrategy;
        this.database = database;
    }

    public V get(K key) {
        CacheNode<K, V> targetNode = distributionStrategy.getNode(key);
        if (targetNode == null) {
            throw new IllegalStateException("No cache nodes configured.");
        }

        V value = targetNode.get(key);
        
        if (value == null) {
            System.out.println("[DistributedCache] Cache MISS for key: " + key + ". Fetching from Database...");
            value = database.get(key);
            if (value != null) {
                targetNode.put(key, value);
            }
        } else {
            System.out.println("[DistributedCache] Cache HIT for key: " + key + " on node " + targetNode.getNodeId());
        }

        return value;
    }

    public void put(K key, V value) {
        // Assume database must have latest values synchronously or externally
        database.put(key, value); 

        CacheNode<K, V> targetNode = distributionStrategy.getNode(key);
        if (targetNode != null) {
            targetNode.put(key, value);
            System.out.println("[DistributedCache] Added/Updated key: " + key + " on node " + targetNode.getNodeId());
        } else {
             throw new IllegalStateException("No cache nodes configured.");
        }
    }
}
