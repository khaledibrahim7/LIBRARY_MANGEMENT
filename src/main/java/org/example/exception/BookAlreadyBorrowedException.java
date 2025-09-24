package org.example.exception;

public class BookAlreadyBorrowedException extends Exception{

   public BookAlreadyBorrowedException(String  msg ){
        super(msg);
    }
}
