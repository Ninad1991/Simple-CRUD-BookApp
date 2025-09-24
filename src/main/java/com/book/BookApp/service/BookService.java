package com.book.BookApp.service;

import com.book.BookApp.Exception.AuthorNotFoundException;
import com.book.BookApp.bookDTO.BookDTO;
import com.book.BookApp.bookDTO.ResponseDTO;
import com.book.BookApp.model.Book;
import com.book.BookApp.repository.BookRepo;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookService {

    @Autowired
    BookRepo bookRepo;

    @Autowired
    ModelMapper modelMapper;


    public ResponseDTO createBook(BookDTO bookDto) {
        Book book = new Book();
        book.setTitle(bookDto.getTitle());
        book.setAuthor(bookDto.getAuthor());
        bookRepo.save(book);
        return modelMapper.map(book, ResponseDTO.class);
    }

    public ResponseDTO editBookById(Long bookId,BookDTO bookDTO) {
        Book newBook = bookRepo.getBooksById(bookId);
        newBook.setTitle(bookDTO.getTitle());
        newBook.setAuthor(bookDTO.getAuthor());
        bookRepo.save(newBook);
        return modelMapper.map(newBook, ResponseDTO.class);
    }

    public List<ResponseDTO> getAllBooks() {
        List<Book> books = bookRepo.findAll();

        return books.stream()
                .map(book -> modelMapper.map(book, ResponseDTO.class))
                .collect(Collectors.toList());
    }

    public List<ResponseDTO> getbyAuthor(String author) {
        List<Book> bookList = bookRepo.getByAuthor(author);

        if(bookList.isEmpty()){
            throw new AuthorNotFoundException("Author with name: " + author +" not found");
        }

        return bookList.stream()
                .map(book -> modelMapper.map(book, ResponseDTO.class))
                .collect(Collectors.toList());

    }
}
