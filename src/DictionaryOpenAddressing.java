
public class DictionaryOpenAddressing<K, V> implements Dictionary<K, V> {
    private static class Entry<K, V> {
        K key;
        V value;

        Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }
    private Entry<K, V>[] tabel;
    private int størelse;
    private final Entry<K, V> DELETED = new Entry<>(null, null);
    public DictionaryOpenAddressing(int mængde) {
        tabel = (Entry<K, V>[]) new Entry[mængde];
        størelse = 0;
    }
    public V put(K key, V value) {
        int hash = Math.abs(key.hashCode()) % tabel.length;

        for (int i = 0; i < tabel.length; i++) {
            int current = (hash + i) % tabel.length;
            Entry<K, V> entry = tabel[current];
            if (entry == null) {
                tabel[current] = new Entry<>(key, value);
                størelse++;
            }
            if (entry != DELETED && entry.key.equals(key)) {
                V oldValue = entry.value;
                entry.value = value;
                return oldValue;
            }
        }
        return null;
    }
    public V get(K key) {
        int hash = Math.abs(key.hashCode()) % tabel.length;
        for (int i = 0; i < tabel.length; i++) {
            int current = (hash + i) % tabel.length;
            Entry<K, V> entry = tabel[current];
            if (entry != DELETED && entry.key.equals(key)) {
                return entry.value;
            }
        }
        return null;
    }
    public V remove(K key) {
        int hash = Math.abs(key.hashCode()) % tabel.length;
        for (int i = 0; i < tabel.length; i++) {
            int current = (hash + i) % tabel.length;
            Entry<K, V> entry = tabel[current];
            if (entry != DELETED && entry.key.equals(key)) {
                V oldValue = entry.value;
                tabel[current] = DELETED;
                størelse--;
                return oldValue;
            }
        }
        return null;
    }
    public int size() {
        return størelse;
    }
    public boolean isEmpty() {
        if (størelse == 0){
            return true ;
        }else
            return false;

    }

}
