package com.fifgroup.restfifsetupntmc.controller;

import com.fifgroup.restfifsetupntmc.DTO.*;
import com.fifgroup.restfifsetupntmc.Entity.Book;
import com.fifgroup.restfifsetupntmc.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@CrossOrigin(origins = "*")
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks() {
        return bookService.getAllBooks();
    }

    @GetMapping("/stock")
    public ResponseEntity<List<BookStockDto>> getAllBooksWithStock() {
        return bookService.getAllBooksWithStock();
    }

    @GetMapping("/count")
    public ResponseEntity<Long> countBooks() {
        return bookService.countBooks();
    }

    @PostMapping
    public ResponseEntity<?> createBookWithStock(@RequestBody CreateBookDto request) {
        return bookService.createBookWithStock(request);
    }

    @PutMapping
    public ResponseEntity<?> updateBookWithStock(@RequestBody UpdateBookDto request) {
        return bookService.updateBookWithStock(request);
    }

    @GetMapping("/{idBook}")
    public ResponseEntity<?> getBookDetailForDelete(@PathVariable Long idBook) {
        return bookService.getBookDetailForDelete(idBook);
    }

    @DeleteMapping("/{idBook}")
    public ResponseEntity<?> deleteBookWithStock(@PathVariable Long idBook) {
        return bookService.deleteBookWithStock(idBook);
    }
}