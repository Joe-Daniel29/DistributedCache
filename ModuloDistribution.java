import java.util.ArrayList;
import java.util.List;

public class ModuloDistribution<K, V> implements DistributionStrategy<K, V> {
    private final List<CacheNode<K, V>> nodes;

    public ModuloDistribution() {
        this.nodes = new ArrayList<>();
    }

    @Override
    public void addNode(CacheNode<K, V> node) {
        if (!nodes.contains(node)) {
            nodes.add(node);
        }
    }

    @Override
    public void removeNode(CacheNode<K, V> node) {
        nodes.remove(node);
    }

    @Override
    public CacheNode<K, V> getNode(K key) {
        if (nodes.isEmpty()) {
            return null;
        }
        int hash = key.hashCode();
        int index = (hash & 0x7FFFFFFF) % nodes.size();
        return nodes.get(index);
    }
}
