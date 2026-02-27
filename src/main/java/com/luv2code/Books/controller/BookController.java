package com.luv2code.Books.controller;

import com.luv2code.Books.entity.BookRequest;
import com.luv2code.Books.exception.BookErrorResponse;
import com.luv2code.Books.exception.BookNotFoundException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.luv2code.Books.entity.Book;

import java.util.ArrayList;
import java.util.List;

@Tag(name= "Books Rest API Endpoints", description = "Operations related to books")
@RestController
@RequestMapping("/api/books")
public class BookController {

    private final List<Book> books;

    public BookController() {
        books = new ArrayList<>(List.of(
                new Book(1,"Computer Science Pro", "Chad Darby", "Computer Science", 5),
                new Book(2,"Java Spring Master", "Eric Roby", "Computer Science", 5),
                new Book(3,"Why 1+1 Rocks", "Adil A.", "Math", 5),
                new Book(4,"How Bear's Hibernate", "Bob B.", "Science", 2),
                new Book(5,"A Pirate's Treasure", "Curt C.", "History", 3),
                new Book(6,"Why 2+2 is Better", "Dan D.", "Math", 1)

        ));
    }

    @Operation(summary = "Get all books", description = "Retrieve a list of all books")
    @ResponseStatus(HttpStatus.OK)
    @GetMapping
    public List<Book> getBooks(@Parameter(description = "Optional query parameter")
                                   @RequestParam(required = false) String category){
        if(category == null)
            return books;
        else
            return books.stream()
                    .filter(book -> book.getCategory().equalsIgnoreCase(category))
                    .toList();
    }

    @Operation(summary = "Get book by id", description = "Retrieve specific book by id")
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/{id}")
    public Book getBookByTitle(@Parameter(description = "Id of the book to be retrieved")
                                   @PathVariable @Min(value = 1) long id){
        return books.stream().
                filter(book -> book.getId() == id)
                .findFirst()
                .orElseThrow(() -> new BookNotFoundException("Book with id: "+id+" was not found"));
    }

    @Operation(summary = "Create a new book", description = "Add a new book")
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public void createBook(@Valid @RequestBody BookRequest bookRequest){
        long id = books.isEmpty()? 1:books.get(books.size()-1).getId()+1;
        books.add(bookRequest.convertToBook(id));
    }

    @Operation(summary = "Update a book", description = "Updating data of an existing book")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PutMapping("/{id}")
    public Book updateBook(@Parameter(description = "Id of the book to update")
                               @PathVariable @Min(value = 1) long id, @Valid @RequestBody BookRequest bookRequest){
       for(int i=0;i<books.size();i++){
           if(books.get(i).getId() == id){
               books.set(i,bookRequest.convertToBook(id));
               return books.get(i);
           }
       }
       throw new BookNotFoundException("Book with id: "+id+" was not found");
    }

    @Operation(summary = "Delete a book", description = "Deleting an existing book")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void deleteBook(@Parameter(description = "Id of the book to delete")
                               @PathVariable @Min(value = 1) long id){
        books.stream().
                filter(book -> book.getId() == id)
                .findFirst()
                .orElseThrow(() -> new BookNotFoundException("Book with id: "+id+" was not found"));
        books.removeIf(book -> book.getId() == id);
    }

}
