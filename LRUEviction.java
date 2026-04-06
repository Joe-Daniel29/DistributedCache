import java.util.LinkedHashMap;

public class LRUEviction<K> implements EvictionPolicy<K> {
    private final LinkedHashMap<K, Boolean> accessOrder;

    public LRUEviction() {
        this.accessOrder = new LinkedHashMap<>(16, 0.75f, true);
    }

    @Override
    public void onAccess(K key) {
        accessOrder.put(key, true);
    }

    @Override
    public void onPut(K key) {
        accessOrder.put(key, true);
    }

    @Override
    public void onRemove(K key) {
        accessOrder.remove(key);
    }

    @Override
    public K evict() {
        if (accessOrder.isEmpty()) {
            return null;
        }
        K eldest = accessOrder.entrySet().iterator().next().getKey();
        accessOrder.remove(eldest);
        return eldest;
    }
}
