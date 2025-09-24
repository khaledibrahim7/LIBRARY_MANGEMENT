package org.example;

import java.util.*;

public class User  implements Observer  {

     private String name;
     private int id ;
     private String phoneNumber;
     Set<Book>borrowBooks = new LinkedHashSet<>();

    public User(String name, int id, String phoneNumber) {
        this.name = name;
        this.id = id;
        this.phoneNumber = phoneNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public Set<Book> getBorrowBooks() {
        return Collections.unmodifiableSet(borrowBooks);

    }

    @Override
    public String toString() {
        return "User{" +
                "name='" + name + '\'' +
                ", id=" + id +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", borrowBooks=" + borrowBooks +
                '}';
    }

    @Override
    public void update(String message) {
        System.out.println("Notification for " + name + ": " + message);

    }


}
