package com.hollowsoft.publicLibrary.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.http.ResponseEntity;
import org.springframework.beans.factory.annotation.Autowired;
import com.hollowsoft.publicLibrary.service.LibraryService;
import com.hollowsoft.publicLibrary.model.Book;
import com.hollowsoft.publicLibrary.model.User;
import java.util.List;

@RestController
@RequestMapping("/api")
public class LibraryController {

    private final LibraryService libraryService;

    @Autowired
    public LibraryController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @PostMapping("/users")
    public ResponseEntity<User> createUser(@RequestBody User user) {
        User saved = libraryService.createUser(user);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<User> getUser(@PathVariable String id) {
        return libraryService.getUser(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/books")
    public ResponseEntity<Book> createBook(@RequestBody Book book) {
        Book saved = libraryService.createBook(book);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/books")
    public ResponseEntity<List<Book>> listBooks() {
        return ResponseEntity.ok(libraryService.listBooks());
    }

    @GetMapping("/books/{id}")
    public ResponseEntity<Book> getBook(@PathVariable String id) {
        return libraryService.getBook(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/books/{id}/checkout")
    public ResponseEntity<Book> checkoutBook(@PathVariable String id, @RequestParam String userId) {
        Book updated = libraryService.checkoutBook(userId, id);
        return ResponseEntity.ok(updated);
    }

    @PostMapping("/books/{id}/return")
    public ResponseEntity<Book> returnBook(@PathVariable String id, @RequestParam String userId) {
        Book updated = libraryService.returnBook(userId, id);
        return ResponseEntity.ok(updated);
    }
}
