package Pattern.HashMap;

public class MyHashMap <K, V>{
    private static int capacity = 1 << 4;
    private static int maximumCapacity = 1 << 31;
    public Entry[] hashTable;
    public MyHashMap(){
        hashTable = new Entry[capacity];
    }
    public void put(K k, V v){
        int hashCode = k.hashCode() % capacity;
        Entry entry = new Entry(k, v);
        Entry node = hashTable[hashCode];
        if(node == null){
            hashTable[hashCode] = new Entry(k, v);
        }
        else{
            Entry previous = node;
            while(node != null){
                if(node.key == k){
                    node.value = v;
                    return;
                }
                node = node.next;
            }
            previous.next = new Entry(k, v);
        }
    }
    public V get(K k){
        int hashCode = k.hashCode() % capacity;
        Entry node = hashTable[hashCode];
        if(node == null){
            return null;
        }
        else{
            while(node != null){
                if(node.key.equals(k)){
                    return (V) node.value;
                }
                node = node.next;
            }
        }
        return null;
    }
     class Entry <K, V>{
       public K key;
       public V value;
       public Entry next;
       Entry(K k, V v){
           this.key = k; this.value = v;
       }
    }

}
