package com.book.BookApp.repository;

import com.book.BookApp.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Repository
public interface BookRepo extends JpaRepository<Book, Integer> {

    Book getBooksById(Long bookId);

    List<Book> getByAuthor(String author);
}
