public interface DistributionStrategy<K, V> {
    void addNode(CacheNode<K, V> node);
    void removeNode(CacheNode<K, V> node);
    CacheNode<K, V> getNode(K key);
}
