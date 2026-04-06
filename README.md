# Distributed Cache System (LLD)
---

## Class Diagram

```mermaid
classDiagram
    direction LR

    class Database~K, V~ {
      <<interface>>
      +V get(K key)
      +void put(K key, V value)
    }

    class DummyDatabase~K, V~ {
      -Map~K, V~ store
    }

    class DistributionStrategy~K, V~ {
      <<interface>>
      +void addNode(CacheNode node)
      +void removeNode(CacheNode node)
      +CacheNode getNode(K key)
    }

    class ModuloDistribution~K, V~ {
      -List~CacheNode~ nodes
    }

    class EvictionPolicy~K~ {
      <<interface>>
      +void onAccess(K key)
      +void onPut(K key)
      +void onRemove(K key)
      +K evict()
    }

    class LRUEviction~K~ {
      -LinkedHashMap~K, Boolean~ accessOrder
    }

    class CacheNode~K, V~ {
      -String nodeId
      -int capacity
      -Map~K, V~ store
      -EvictionPolicy evictionPolicy
      +V get(K key)
      +void put(K key, V value)
      +void remove(K key)
      +String getNodeId()
    }

    class DistributedCache~K, V~ {
      -DistributionStrategy distributionStrategy
      -Database database
      +V get(K key)
      +void put(K key, V value)
    }

    Database <|.. DummyDatabase
    DistributionStrategy <|.. ModuloDistribution
    EvictionPolicy <|.. LRUEviction

    DistributedCache --> DistributionStrategy
    DistributedCache --> Database
    DistributionStrategy --> CacheNode
    CacheNode *-- EvictionPolicy
```
