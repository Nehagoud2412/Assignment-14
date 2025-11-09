package com.codegnan.assignment14;


public class LibrarySystem {
 public static void main(String[] args) {
     
     Book book1 = new Book("The Alchemist", "Paulo Coelho");
     Book book2 = new Book("1984", "George Orwell");

    
     System.out.println("Initial Book Information:");
     book1.displayInfo();
     book2.displayInfo();
     book1.borrowBook();
     
     book1.borrowBook();
    
     book1.returnBook();
     
     book1.returnBook();

     
     System.out.println("Updated Book Information for first book:");
     book1.displayInfo();
 }
}
