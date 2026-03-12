package ru.veronika.naujava.repository;

import ru.veronika.naujava.exception.NotFoundBookException;

import java.util.Optional;

public interface BooksRepository<T,ID>
{
    void create(T entity);
    Optional<T> get(ID id);
    void update(ID id, boolean isAvailable, boolean isBorrow, String borrowedBy);
    void delete(ID id);
}
