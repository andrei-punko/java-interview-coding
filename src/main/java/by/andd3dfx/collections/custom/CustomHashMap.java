package by.andd3dfx.collections.custom;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * @see <a href="https://youtu.be/-GECqwRV8Uw">Video solution</a>
 */
public class CustomHashMap<K, V> {

    private static final int BUCKETS_COUNT = 16;

    private CustomLinkedList<CustomEntry<K, V>>[] buckets;
    private V valueForNullKey;
    private boolean containsNullKey;
    private int size = 0;

    public CustomHashMap() {
        initialize();
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public V get(Object key) {
        if (key == null) {
            return valueForNullKey;
        }

        int bucketNumber = determineBucketNumber(key);
        if (buckets[bucketNumber].isEmpty()) {
            return null;
        }

        for (var curr : buckets[bucketNumber]) {
            if (checkEquality(key, curr.getKey())) {
                return curr.getValue();
            }
        }
        return null;
    }

    public V put(K key, V value) {
        if (key == null) {
            V oldValue = valueForNullKey;
            valueForNullKey = value;
            if (!containsNullKey) {
                containsNullKey = true;
                size++;
            }
            return oldValue;
        }

        int bucketNumber = determineBucketNumber(key);
        if (buckets[bucketNumber].isEmpty()) {
            buckets[bucketNumber].add(new CustomEntry<>(key, value));
            size++;
            return null;
        }

        for (var curr : buckets[bucketNumber]) {
            if (checkEquality(key, curr.getKey())) {
                V oldValue = curr.getValue();
                curr.setValue(value);
                return oldValue;
            }
        }

        buckets[bucketNumber].add(new CustomEntry<>(key, value));
        size++;
        return null;
    }

    public boolean containsKey(Object key) {
        if (key == null) {
            return containsNullKey;
        }

        int bucketNumber = determineBucketNumber(key);
        for (var curr : buckets[bucketNumber]) {
            if (checkEquality(key, curr.getKey())) {
                return true;
            }
        }
        return false;
    }

    public boolean containsValue(V value) {
        if (containsNullKey && checkEquality(value, valueForNullKey)) {
            return true;
        }
        for (var bucket : buckets) {
            for (var curr : bucket) {
                if (checkEquality(value, curr.getValue())) {
                    return true;
                }
            }
        }
        return false;
    }

    public V remove(Object key) {
        if (key == null) {
            if (!containsNullKey) {
                return null;
            }
            var result = valueForNullKey;
            valueForNullKey = null;
            containsNullKey = false;
            size--;
            return result;
        }

        int bucketNumber = determineBucketNumber(key);
        for (var curr : buckets[bucketNumber]) {
            if (checkEquality(key, curr.getKey())) {
                final V result = curr.getValue();
                buckets[bucketNumber].remove(curr);
                size--;
                return result;
            }
        }
        return null;
    }

    public void clear() {
        initialize();
    }

    public CustomHashSet<K> keySet() {
        CustomHashSet<K> result = new CustomHashSet<>();
        if (containsNullKey) {
            result.add(null);
        }
        for (var iterator = keyIterator(); iterator.hasNext(); ) {
            result.add(iterator.next());
        }
        return result;
    }

    Iterator<K> keyIterator() {
        return new KeyIterator<>(buckets);
    }

    private int determineBucketNumber(Object key) {
        return Math.abs(key.hashCode() % BUCKETS_COUNT);
    }

    private class KeyIterator<E> implements Iterator<E> {
        private final CustomLinkedList<CustomEntry<E, V>>[] buckets;
        private int currentBucketIndex;
        private Iterator<CustomEntry<E, V>> currentIterator;

        public KeyIterator(CustomLinkedList<CustomEntry<E, V>>[] buckets) {
            this.buckets = buckets;
            currentBucketIndex = 0;
            currentIterator = buckets[currentBucketIndex].iterator();
        }

        @Override
        public boolean hasNext() {
            if (currentIterator.hasNext()) {
                return true;
            }
            if (currentBucketIndex < buckets.length - 1) {
                currentBucketIndex++;
                currentIterator = buckets[currentBucketIndex].iterator();
                return hasNext();
            }
            return false;
        }

        @Override
        public E next() {
            if (currentIterator.hasNext()) {
                return currentIterator.next().getKey();
            }
            if (currentBucketIndex < buckets.length - 1) {
                currentBucketIndex++;
                currentIterator = buckets[currentBucketIndex].iterator();
                return next();
            }
            throw new NoSuchElementException();
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (containsNullKey) {
            sb.append("null->%s, ".formatted(valueForNullKey));
        }
        for (var bucket : buckets) {
            for (var item : bucket) {
                sb.append("%s->%s, ".formatted(item.getKey(), item.getValue()));
            }
        }
        if (sb.isEmpty()) {
            return "{}";
        }
        return "{" + sb.substring(0, sb.length() - 2) + "}";
    }

    private boolean checkEquality(Object o1, Object o2) {
        if (o1 == null) {
            return o2 == null;
        }
        return o1.equals(o2);
    }

    @SuppressWarnings("unchecked")
    private void initialize() {
        buckets = new CustomLinkedList[BUCKETS_COUNT];
        for (var i = 0; i < BUCKETS_COUNT; i++) {
            buckets[i] = new CustomLinkedList<>();
        }
        valueForNullKey = null;
        containsNullKey = false;
        size = 0;
    }
}
