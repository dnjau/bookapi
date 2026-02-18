package books.api.demo.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import books.api.demo.dto.BookDto;
import books.api.demo.entity.Book;
import books.api.demo.exception.ResourceNotFoundException;
import books.api.demo.mapper.BookMapper;
import books.api.demo.repository.BookRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookMapper bookMapper;
    private final BookRepository bookRepository;
    private static final Logger logger = LoggerFactory.getLogger(BookService.class);

    public List<BookDto.Response> getAllBooks(){
        
        return bookRepository.findAll()
                .stream()
                .map(bookMapper::toResponse)
                .toList();
    }

    public BookDto.Response getBookById(Long id){
        return bookMapper.toResponse(bookRepository.findById(id).orElseThrow());
    }

    public BookDto.Response createBook(BookDto.Request request){
        Book book = bookMapper.toEntity(request);
        return bookMapper.toResponse(bookRepository.save(book));
    }

    public BookDto.Response updateBook(Long id, BookDto.Request request){
        Book book = findOrThrow(id);
        bookMapper.updateEntity(request, book);
        return bookMapper.toResponse(bookRepository.save(book));
    }

    public void deleteBook(Long id){
        if(!bookRepository.existsById(id)){
            throw new ResourceNotFoundException("Book with Id "+id + " not found");
        }
        bookRepository.deleteById(id);
    }

    private Book findOrThrow(Long  id){
        return bookRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Book with Id "+id + " not found"));
    }
}
