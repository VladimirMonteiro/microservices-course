package outercode.com.exchange_service.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import outercode.com.exchange_service.environment.InstanceInformationService;
import outercode.com.exchange_service.models.Exchange;
import outercode.com.exchange_service.repositories.ExchangeRepository;

import java.math.BigDecimal;

@Tag(name = "Exchange endpoint")
@RestController
@RequestMapping("/exchange-service")
public class ExchangeController {

    @Autowired
    InstanceInformationService service;

    @Autowired
    ExchangeRepository repository;

    @GetMapping(value = "/{amount}/{from}/{to}")
    @Operation(summary = "Convert amount")
    public Exchange getExchange (@PathVariable("amount") BigDecimal amount,
                                 @PathVariable("from") String from,
                                 @PathVariable("to") String to) {

        var exchange = repository.findByFromAndTo(from, to);

        if (exchange == null) throw new RuntimeException("Currency unsupported");

        BigDecimal conversionFactor = exchange.getConversionFactor();
        BigDecimal convertedValue = conversionFactor.multiply(amount);
        exchange.setConvertedValue(convertedValue);
        exchange.setEnvironment("PORT " + service.retrieveServerPort());

        return exchange;
    }
}
