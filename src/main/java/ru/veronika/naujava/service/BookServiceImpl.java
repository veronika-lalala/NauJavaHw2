package ru.veronika.naujava.service;

import org.springframework.stereotype.Service;
import ru.veronika.naujava.enity.Book;
import ru.veronika.naujava.exception.NotFoundBookException;
import ru.veronika.naujava.repository.BooksRepository;

import java.util.Optional;

@Service
public class BookServiceImpl implements BookService
{
    private final BooksRepository booksRepository;
    public BookServiceImpl(BooksRepository booksRepository){
        this.booksRepository=booksRepository;
    }

    @Override
    public void addNewBook(Long id, String name, String author)
    {
        Book book=new Book(id,name,author);
        booksRepository.create(book);
    }

    @Override
    public void deleteBookById(Long id)
    {
        booksRepository.delete(id);
    }

    @Override
    public boolean isAvailableById(Long id) throws NotFoundBookException
    {
        Optional<Book>optBook=booksRepository.get(id);
        if(optBook.isPresent()){
            Book book=optBook.get();
            if(book.isAvailable()){
                return true;
            }
            return false;

        }else{
            throw new NotFoundBookException("Книга не найдена");
        }
    }

    @Override
    public boolean borrowBookById(Long id,String borrowedBy) throws NotFoundBookException
    {
        Optional<Book> optBook=booksRepository.get(id);
        if(optBook.isPresent()){
            Book book=optBook.get();
            if(book.isAvailable()){
               booksRepository.update(id,false,true,borrowedBy);
               return true;
            }
            return false;
        }else{
            throw new NotFoundBookException("Книга не найдена");
        }
    }
}
