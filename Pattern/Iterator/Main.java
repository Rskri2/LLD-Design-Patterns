package Pattern.Iterator;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Book> list = Arrays.asList(new Book("Gulliver Travels"), new Book("Canterville Ghost"));
        Library library = new Library(list);
        BookIterator iterator = new BookIterator(list);
        while (iterator.hasNext()){
            Book book1 = iterator.next();
            System.out.println(book1.getName());
        }
    }
}
