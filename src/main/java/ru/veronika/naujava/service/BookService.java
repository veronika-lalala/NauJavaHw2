package ru.veronika.naujava.service;

import ru.veronika.naujava.enity.Book;
import ru.veronika.naujava.exception.NotFoundBookException;

public interface BookService
{
    void addNewBook(Long id, String name, String author);
    void deleteBookById(Long id);
    boolean isAvailableById(Long id) throws NotFoundBookException;
    boolean borrowBookById(Long id,String borrowedBy) throws NotFoundBookException;
}
