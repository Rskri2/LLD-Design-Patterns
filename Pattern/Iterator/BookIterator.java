package Pattern.Iterator;

import java.util.List;

public class BookIterator implements MyIterator{
    List<Book> books;
    int index;
    public BookIterator(List<Book> books){
        this.books = books;
    }

    @Override
    public boolean hasNext() {
        return index < books.size();
    }
    @Override
    public Book next() {
        return books.get(index++);
    }
}
