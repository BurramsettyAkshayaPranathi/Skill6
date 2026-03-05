package com.klu.librarydemoProject.controller;


import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;
import com.klu.librarydemoProject.model.Book;

@RestController
public class LibraryController {

    private List<Book> bookList = new ArrayList<>();

   
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Online Library System!";
    }

  
    @GetMapping("/count")
    public int count() {
        return 100;
    }

  
    @GetMapping("/price")
    public double price() {
        return 499.99;
    }

  
    @GetMapping("/books")
    public List<String> books() {
        List<String> titles = new ArrayList<>();
        titles.add("Spring Boot");
        titles.add("Java Programming");
        titles.add("Microservices");
        return titles;
    }

   
    @GetMapping("/books/{id}")
    public String getBookById(@PathVariable int id) {
        return "Details of Book ID: " + id;
    }

    @GetMapping("/search")
    public String search(@RequestParam String title) {
        return "Searching for book titled: " + title;
    }

    
    @GetMapping("/author/{name}")
    public String author(@PathVariable String name) {
        return "Books written by Author: " + name;
    }

 
    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book) {
        bookList.add(book);
        return "Book added successfully!";
    }

  
    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {
        return bookList;
    }
}