package outercode.com.book_service.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import outercode.com.book_service.environment.InstanceInformationService;
import outercode.com.book_service.models.Book;
import outercode.com.book_service.proxy.ExchangeProxy;
import outercode.com.book_service.repository.BookRepository;

import java.util.HashMap;

@Tag(name = "Book endpoint")
@RestController
@RequestMapping(value = "/book-service")
public class BookController {

    @Autowired
    private InstanceInformationService informationService;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private ExchangeProxy proxy;

    @GetMapping(value = "/{id}/{currency}")
    @Operation(summary = "Find specific book by your ID.")
    public Book findBook (@PathVariable Long id, @PathVariable String currency) {

        var port = informationService.retrieveServerPort();
        var book = bookRepository.findById(id).orElseThrow();



        var exchange = proxy.getExchange(book.getPrice(), "USD", currency);

        book.setEnvironment("BOOK PORT: "+ port + " EXCHANGE PORT: " + exchange.getEnvironment());
        book.setPrice(exchange.getConvertedValue());
        book.setCurrency(currency);
        return book;
    }

    // USING RESTCLIENT
    /*
     @GetMapping(value = "/{id}/{currency}")
    public Book findBook (@PathVariable Long id, @PathVariable String currency) {

        var port = informationService.retrieveServerPort();
        var book = bookRepository.findById(id).orElseThrow();

        HashMap<String, String> params = new HashMap<>();
        params.put("amount", book.getPrice().toString());
        params.put("from", "USD");
        params.put("to", currency);

        RestClient restClient = RestClient.create();

        var exchange = restClient.get()
                .uri("http://localhost:8000/exchange-service/{amount}/{from}/{to}", params)
                .retrieve()
                .body(ExchangeDTO.class);

        book.setEnvironment(port);
        book.setPrice(exchange.getConvertedValue());
        book.setCurrency(currency);
        return book;
    }
    *
    *
    *
    * */
}
