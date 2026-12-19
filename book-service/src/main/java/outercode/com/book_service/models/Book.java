package outercode.com.book_service.models;

import lombok.*;

import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Book {

    private Long id;
    private String author;
    private String title;
    private Date launchDate;
    private Double price;
    private String currency;
    private String environment;
}
