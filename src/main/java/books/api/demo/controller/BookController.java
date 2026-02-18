package books.api.demo.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import books.api.demo.dto.BookDto;
import books.api.demo.service.BookService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = "/api/books")
@Tag(name = "Books API", description = "Books CRUD operations")
public class BookController {

    private final BookService bookService;

    @GetMapping()
    @Operation(description = "Get all books")
    public ResponseEntity<List<BookDto.Response>> getAllBooks() {
        return ResponseEntity.ok(bookService.getAllBooks());
    }
    
    @GetMapping("/{id}")
    @Operation(description = "Get book by Id")
    public ResponseEntity<BookDto.Response> getBookById(@PathVariable Long id) {
        return ResponseEntity.ok(bookService.getBookById(id));
    }

    @PostMapping()
    @Operation(description = "Create a new book")
    public ResponseEntity<BookDto.Response> createBook(@Valid @RequestBody BookDto.Request request) {            
        return ResponseEntity.status(HttpStatus.CREATED).body(bookService.createBook(request));
    }

    @PutMapping("/{id}")
    @Operation(description = "Update an existing book")
    public ResponseEntity<BookDto.Response> updateBook(@PathVariable Long id, @Valid @RequestBody BookDto.Request request) {
        return ResponseEntity.ok(bookService.updateBook(id, request));
    }
    
    @DeleteMapping("/{id}")
    @Operation(description = "Delete an existing book")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id){
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }

}
