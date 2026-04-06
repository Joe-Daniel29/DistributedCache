public class Main {
    public static void main(String[] args) {
        System.out.println("Starting Distributed Cache Simulation...\n");

        Database<String, String> database = new DummyDatabase<>();
        database.put("User:1", "Alice");
        database.put("User:2", "Bob");
        database.put("User:3", "Charlie");

        DistributionStrategy<String, String> moduloStrategy = new ModuloDistribution<>();
        
        CacheNode<String, String> nodeA = new CacheNode<>("Node-A", 2, new LRUEviction<>());
        CacheNode<String, String> nodeB = new CacheNode<>("Node-B", 2, new LRUEviction<>());
        
        moduloStrategy.addNode(nodeA);
        moduloStrategy.addNode(nodeB);

        DistributedCache<String, String> distributedCache = new DistributedCache<>(moduloStrategy, database);

        System.out.println("--- Test 1: Cache Misses (Fetch from DB) ---");
        distributedCache.get("User:1");
        distributedCache.get("User:2");

        System.out.println("\n--- Test 2: Cache Hits ---");
        distributedCache.get("User:1");
        distributedCache.get("User:2");
        
        System.out.println("\n--- Test 3: Putting new data (Eviction Triggers) ---");
        // Nodes have a capacity of 2. We keep putting keys until eviction occurs.
        for (int i = 4; i <= 10; i++) {
            distributedCache.put("User:" + i, "Value_" + i); 
        }

        System.out.println("\nSimulation complete.");
    }
}
