package ru.veronika.naujava.exception;

public class NotFoundBookException extends Exception
{
    public NotFoundBookException(String message)
    {
        super(message);
    }
}
