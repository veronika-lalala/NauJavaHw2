package ru.veronika.naujava.repository;

import org.springframework.stereotype.Repository;
import ru.veronika.naujava.enity.Book;
import ru.veronika.naujava.exception.NotFoundBookException;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryBooksRepositoryIImpl implements BooksRepository<Book,Long>
{

    private final Map<Long,Book> bookContainer;
    public InMemoryBooksRepositoryIImpl(Map<Long,Book> bookContainer){
        this.bookContainer =bookContainer;
    }

    @Override
    public void create(Book entity)
    {
        if(!bookContainer.containsKey(entity.getId())){
            bookContainer.put(entity.getId(),entity);
        }
    }

    @Override
    public Optional<Book> get(Long id)
    {
        return Optional.ofNullable(bookContainer.get(id));
    }

    @Override
    public void update(Long id, boolean isAvailable, boolean isBorrow, String borrowedBy)
    {
        if(bookContainer.containsKey(id)){
            Book book=bookContainer.get(id);
            book.setBorrowedBy(borrowedBy);
            book.setAvailable(isAvailable);
            book.setBorrow(isBorrow);
        }

    }

    @Override
    public void delete(Long id)
    {
        bookContainer.remove(id);
    }

}
