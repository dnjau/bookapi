package books.api.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import books.api.demo.entity.Book;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> { }
