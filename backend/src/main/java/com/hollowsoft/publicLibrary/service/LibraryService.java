package com.hollowsoft.publicLibrary.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.hollowsoft.publicLibrary.repository.BookRepository;
import com.hollowsoft.publicLibrary.repository.UserRepository;
import com.hollowsoft.publicLibrary.model.Book;
import com.hollowsoft.publicLibrary.model.User;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.util.List;
import java.util.Optional;

@Service
public class LibraryService {

    private final BookRepository bookRepository;
    private final UserRepository userRepository;

    @Autowired
    public LibraryService(BookRepository bookRepository, UserRepository userRepository) {
        this.bookRepository = bookRepository;
        this.userRepository = userRepository;
    }

    public Book createBook(Book book) {
        book.setCheckedOut(false);
        book.setCheckedOutBy(null);
        return bookRepository.save(book);
    }

    public User createUser(User user) {
        return userRepository.save(user);
    }

    public List<Book> listBooks() {
        return bookRepository.findAll();
    }

    public Optional<Book> getBook(String id) {
        return bookRepository.findById(id);
    }

    public Optional<User> getUser(String id) {
        return userRepository.findById(id);
    }

    public Book checkoutBook(String userId, String bookId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found"));

        if (book.isCheckedOut()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Book is already checked out");
        }

        if (user.getCheckedOutBookIds() != null && user.getCheckedOutBookIds().size() >= 10) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "User has reached the maximum number of checked out books (10)");
        }

        // mark book checked out
        book.setCheckedOut(true);
        book.setCheckedOutBy(userId);
        bookRepository.save(book);

        // add to user list
        if (user.getCheckedOutBookIds() == null) {
            user.setCheckedOutBookIds(new java.util.ArrayList<>());
        }
        user.getCheckedOutBookIds().add(bookId);
        userRepository.save(user);

        return book;
    }

    public Book returnBook(String userId, String bookId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found"));

        if (!book.isCheckedOut() || book.getCheckedOutBy() == null || !book.getCheckedOutBy().equals(userId)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Book is not checked out by this user");
        }

        book.setCheckedOut(false);
        book.setCheckedOutBy(null);
        bookRepository.save(book);

        if (user.getCheckedOutBookIds() != null) {
            user.getCheckedOutBookIds().remove(bookId);
            userRepository.save(user);
        }

        return book;
    }
}
