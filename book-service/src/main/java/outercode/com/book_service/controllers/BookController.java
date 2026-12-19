package outercode.com.book_service.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import outercode.com.book_service.environment.InstanceInformationService;
import outercode.com.book_service.models.Book;

import java.util.Date;

@RestController
@RequestMapping(value = "/book-service")
public class BookController {

    @Autowired
    private InstanceInformationService informationService;

    @GetMapping(value = "/{id}/{currency}")
    public Book findBook (@PathVariable Long id, @PathVariable String currency) {
        return new Book(
                1L,
                "Vladimir",
                "Clean Code",
                new Date(),
                15.8,
                "BRL",
                "Port " + informationService.retrieveServerPort());
    }
}
