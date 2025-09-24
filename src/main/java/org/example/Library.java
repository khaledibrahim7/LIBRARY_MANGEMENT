package org.example;

import org.example.exception.BookAlreadyBorrowedException;
import org.example.exception.BookNotBorrowedByUserException;
import org.example.exception.BookNotFoundException;
import org.example.exception.UserNotFoundException;

import java.util.*;

public class Library  {

     private static Library instance;
    Map<Integer ,Book> books = new LinkedHashMap<>();
    Map<Integer , User> users = new LinkedHashMap<>();
    private List<Observer> observers = new ArrayList<>();

    private Library(){}


    public void addObserver (Observer o){
        observers.add(o);
    }

    public void removeObserver (Observer o){
        observers.remove(o);
    }
    private void notifyObservers(String message) {
        for (Observer observer : observers) {
            observer.update(message);
        }
    }


    public static Library getInstance(){
        if (instance == null){
            instance = new Library();
        }
        return instance;
    }

    public void addBook(Book book) {
        books.put(book.getId(), book);
    }


    public void removeBook(int bookId) {
        books.remove(bookId);

    }

    public Book getBook(int bookId) {
        return books.get(bookId);
    }

    public void displayBooks() {
        for (Book book : books.values()) {
            System.out.println(book);
        }
    }


    public void addUser(User user) {
        users.put(user.getId(), user);
    }

    public User getUser(int userId) {
        return users.get(userId);
    }


    public void displayUsers() {
        for (User user : users.values()) {
            System.out.println(user);
        }
    }

    public void borrowBook(int userId, int bookId) throws UserNotFoundException, BookNotFoundException, BookAlreadyBorrowedException {
        User user = users.get(userId);
        Book book = books.get(bookId);

        if (user == null) {
            throw new UserNotFoundException("User not found! ");
        }

        if (book == null) {
            throw new BookNotFoundException("Book not found!");
        }

        if (!book.isAvailable()) {
            throw new BookAlreadyBorrowedException("Book is already borrowed!");

        }

        book.setAvailable(false);
        user.borrowBooks.add(book);
        System.out.println(user.getName() + " borrowed " + book.getTitle());
        notifyObservers(user.getName()+ " borrowed "+ book.getTitle());
    }

    public void returnBook(int userId, int bookId)  throws UserNotFoundException ,BookNotFoundException , BookNotBorrowedByUserException {
        User user = users.get(userId);
        Book book = books.get(bookId);

        if (user == null) {
           throw new UserNotFoundException("User not found!");
        }

        if (book == null) {
           throw new BookNotFoundException("Book not found!");

        }

        if (!user.borrowBooks.contains(book)) {
            throw new BookNotBorrowedByUserException("This user didn't borrow this book!");
        }

        user.borrowBooks.remove(book);
        book.setAvailable(true);
        System.out.println(user.getName() + " returned " + book.getTitle());

        notifyObservers(user.getName()+ " Returned "+ book.getTitle());
    }
}
