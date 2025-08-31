package Pattern.HashMap;

public class Main {
    public static void main(String[] args) {
        MyHashMap<Integer, String> myHashMap = new MyHashMap<>();
        myHashMap.put(1, "Ram");
        System.out.println(myHashMap.get(1));
        myHashMap.put(1, "Shyam");
        System.out.println(myHashMap.get(1));
    }
}
