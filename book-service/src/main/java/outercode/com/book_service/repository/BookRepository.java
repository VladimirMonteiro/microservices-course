package outercode.com.book_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import outercode.com.book_service.models.Book;

public interface BookRepository extends JpaRepository<Book, Long> {


}
