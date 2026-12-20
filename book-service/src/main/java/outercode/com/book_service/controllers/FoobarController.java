package outercode.com.book_service.controllers;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

@RestController
@RequestMapping("/book-service")
public class FoobarController {

    private Logger logger = LoggerFactory.getLogger(FoobarController.class);

    @GetMapping("/foo-bar")
    //@Retry(name = "default")
    //@Retry(name = "foo-bar")
    //@Retry(name = "foo-bar", fallbackMethod = "fallbackMethod")
    //@CircuitBreaker(name = "default", fallbackMethod = "fallbackMethod")
    @RateLimiter(name = "default")
    public String fooBar() {
        logger.info("Request to foo-bar is received!");


//       RestClient.create().get()
//                .uri("http://localhost:8080/foo-bar")
//                .retrieve()
//                .body(String.class);;
        return "Foo bar";
    }

    public String fallbackMethod(Exception ex) {
        return "FallbackMethod foo bar!";
    }
}
