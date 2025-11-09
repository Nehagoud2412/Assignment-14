package com.codegnan.assignment14;
//Book.java
public class Book {
 private String title;
 private String author;
 private boolean isAvailable;

 // Constructor to initialize title, author, and default availability
 public Book(String title, String author) {
     this.title = title;
     this.author = author;
     this.isAvailable = true; // default availability true
 }

 // Method to borrow the book
 public void borrowBook() {
     if (isAvailable) {
         isAvailable = false;
         System.out.println("You have successfully borrowed: " + title);
     } else {
         System.out.println("Sorry, the book '" + title + "' is already borrowed.");
     }
 }

 // Method to return the book
 public void returnBook() {
     if (!isAvailable) {
         isAvailable = true;
         System.out.println("Thank you for returning: " + title);
     } else {
         System.out.println("The book '" + title + "' was not borrowed.");
     }
 }

 // Method to display book information
 public void displayInfo() {
     System.out.println("Book Title: " + title);
     System.out.println("Author: " + author);
     System.out.println("Availability: " + (isAvailable ? "Available" : "Not Available"));
     System.out.println();
 }
}
