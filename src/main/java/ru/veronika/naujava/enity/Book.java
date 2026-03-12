package ru.veronika.naujava.enity;

public class Book
{
    private Long id;
    private String name;
    private String author;
    private boolean isAvailable;
    private boolean isBorrow;
    private String borrowedBy;
    public Book(Long id, String name, String author){
        this.id=id;
        this.name=name;
        this.author=author;
        isAvailable=true;
        isBorrow=false;
        borrowedBy=null;
    }

    public Long getId()
    {
        return id;
    }

    public String getName()
    {
        return name;
    }

    public String getAuthor()
    {
        return author;
    }

    public boolean isAvailable()
    {
        return isAvailable;
    }

    public boolean isBorrow()
    {
        return isBorrow;
    }

    public String getBorrowedBy()
    {
        return borrowedBy;
    }

    public void setAvailable(boolean available)
    {
        isAvailable = available;
    }

    public void setBorrow(boolean borrow)
    {
        isBorrow = borrow;
    }

    public void setBorrowedBy(String borrowedBy)
    {
        this.borrowedBy = borrowedBy;
    }
}

