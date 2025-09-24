package com.book.BookApp.controller;

import com.book.BookApp.bookDTO.BookDTO;
import com.book.BookApp.bookDTO.ResponseDTO;
import com.book.BookApp.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {


    @Autowired
    private BookService bookService;


    @PostMapping("/createbook")
    ResponseEntity<ResponseDTO> createBook(@RequestBody BookDTO bookDTO) {

        if (bookDTO.getTitle() == null) {
            throw new RuntimeException("Title is null");
        }
        ResponseDTO responseDTO = bookService.createBook(bookDTO);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @PutMapping("/{bookId}/editBook")
    ResponseEntity<ResponseDTO> editBook(@PathVariable Long bookId,@RequestBody BookDTO bookDTO) {
        if (bookDTO.getTitle() == null || bookId == null) {
            throw new RuntimeException("Title or Id is null");
        }
        ResponseDTO responseDTO = bookService.editBookById(bookId,bookDTO);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @GetMapping("/getallbooks")
    ResponseEntity<List<ResponseDTO>> getAllBooks() {

        List<ResponseDTO> responseDTO = bookService.getAllBooks();
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @GetMapping("/findbyauthor")
    ResponseEntity<List<ResponseDTO>> getbyAuthor(@RequestParam("author") String author) {

        List<ResponseDTO> responseDTO = bookService.getbyAuthor(author);

       return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }


}
