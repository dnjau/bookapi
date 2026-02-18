package books.api.demo.mapper;

import org.springframework.stereotype.Component;

import books.api.demo.dto.BookDto;
import books.api.demo.entity.Book;

@Component
public class BookMapper {

    public Book toEntity(BookDto.Request request){
        return Book.builder()
                .author(request.getAuthor())
                .email(request.getEmail())
                .phoneNumber(request.getPhoneNumber())
                .title(request.getTitle())
                .build();       
    }

    public BookDto.Response toResponse(Book book)
    {
        return BookDto.Response.builder()
                .author(book.getAuthor())
                .email(book.getEmail())
                .id(book.getId())
                .phoneNumber(book.getPhoneNumber())
                .title(book.getTitle())
                .build();
    }

    public void updateEntity(BookDto.Request request, Book book){
        book.setAuthor(request.getAuthor());
        book.setEmail(request.getEmail());
        book.setPhoneNumber(request.getPhoneNumber());
        book.setTitle(request.getTitle());
    }
}
