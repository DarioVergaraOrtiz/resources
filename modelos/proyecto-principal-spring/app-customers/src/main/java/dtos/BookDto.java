package dtos;

import java.math.BigDecimal;

public class BookDto {
    private Long id;
    private String isbn;
    private String title;
    private BigDecimal price;
    private Long authorId;

    public BookDto() {}

    public BookDto(Long id, String isbn, String title, BigDecimal price, Long authorId) {
        this.id = id;
        this.isbn = isbn;
        this.title = title;
        this.price = price;
        this.authorId = authorId;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public Long getAuthorId() { return authorId; }
    public void setAuthorId(Long authorId) { this.authorId = authorId; }
}
