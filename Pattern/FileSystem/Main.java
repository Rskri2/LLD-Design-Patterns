package Pattern.FileSystem;

public class Main {
    public static void main(String[] args) {
        Directory ds = new Directory("Movies");
        File file = new File("Hulchul");
        File file2 = new File("Border");
        ds.add(file);
        Directory ds2 = new Directory("Comedy Movies");
        ds2.add(file2);
        ds.add(ds2);
        ds.ls();
    }
}
