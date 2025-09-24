package org.example;

public class Main {
    public static void main(String[] args) {

        Library library = Library.getInstance();

        Book book = new Book(1, 1500, "James", "java", true);
        Book book1 = new Book(2, 500, "Jame", "nodejs", true);
        Book book2 = new Book(3, 400, "Nelson", "Data Structures", true);
        Book book3 = new Book(4, 250, "Remy", "DataBase", true);
        Book book4 = new Book(5, 500, "jackson", "python", true);


        User user = new User("Khaled", 1, "01012345678");
        User user1 = new User("Sara", 2, "01198765432");

        library.addObserver(user);
        library.addObserver(user1);
        library.addUser(user);
        library.addUser(user1);


        library.addBook(book);
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);
        library.addBook(book4);



        System.out.println("\n All Books:  ");
        library.displayBooks();

        try {
            System.out.println("\n Khaled tries to borrowBook: ");
            library.borrowBook(1, 1);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }


        try {
            System.out.println("\n Sara tries to borrowBook: ");
            library.borrowBook(2, 1);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }


        try {

            System.out.println("\n Khaled returned the borrowed book:");
            library.returnBook(1, 1);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            System.out.println("\nKhaled tries to borrowBook: ");
            library.borrowBook(1, 4);
        } catch (Exception e) {
            System.out.println(e.getMessage());

        }

        try {
            System.out.println(" \nSara tries again:");
            library.borrowBook(2, 1);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\n All Users:");
        library.displayUsers();

        System.out.println(" \n ");
        library.removeBook(4);


        System.out.println("\n Get Book: " + library.getBook(3));

    }


}

