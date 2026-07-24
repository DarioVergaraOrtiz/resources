package dtos;

import java.math.BigDecimal;

public class BookAuthorResumenDto {
    private Long bookId;
    private String isbn;
    private String title;
    private BigDecimal price;
    private AuthorDto author;

    public BookAuthorResumenDto() {}

    public BookAuthorResumenDto(Long bookId, String isbn, String title, BigDecimal price, AuthorDto author) {
        this.bookId = bookId;
        this.isbn = isbn;
        this.title = title;
        this.price = price;
        this.author = author;
    }

    public Long getBookId() { return bookId; }
    public void setBookId(Long bookId) { this.bookId = bookId; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public AuthorDto getAuthor() { return author; }
    public void setAuthor(AuthorDto author) { this.author = author; }
}
