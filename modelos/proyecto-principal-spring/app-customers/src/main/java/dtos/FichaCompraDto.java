package dtos;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class FichaCompraDto {
    private Long orderId;
    private LocalDateTime orderDate;
    private BigDecimal totalAmount;
    private String customerName;
    private String customerEmail;
    private List<DetalleItemDto> items;

    public FichaCompraDto() {}

    public FichaCompraDto(Long orderId, LocalDateTime orderDate, BigDecimal totalAmount, String customerName, String customerEmail, List<DetalleItemDto> items) {
        this.orderId = orderId;
        this.orderDate = orderDate;
        this.totalAmount = totalAmount;
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.items = items;
    }

    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }

    public LocalDateTime getOrderDate() { return orderDate; }
    public void setOrderDate(LocalDateTime orderDate) { this.orderDate = orderDate; }

    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getCustomerEmail() { return customerEmail; }
    public void setCustomerEmail(String customerEmail) { this.customerEmail = customerEmail; }

    public List<DetalleItemDto> getItems() { return items; }
    public void setItems(List<DetalleItemDto> items) { this.items = items; }

    public static class DetalleItemDto {
        private Long bookId;
        private String bookTitle;
        private String bookIsbn;
        private Integer quantity;
        private BigDecimal price;
        private BigDecimal subtotal;

        public DetalleItemDto() {}

        public DetalleItemDto(Long bookId, String bookTitle, String bookIsbn, Integer quantity, BigDecimal price, BigDecimal subtotal) {
            this.bookId = bookId;
            this.bookTitle = bookTitle;
            this.bookIsbn = bookIsbn;
            this.quantity = quantity;
            this.price = price;
            this.subtotal = subtotal;
        }

        public Long getBookId() { return bookId; }
        public void setBookId(Long bookId) { this.bookId = bookId; }

        public String getBookTitle() { return bookTitle; }
        public void setBookTitle(String bookTitle) { this.bookTitle = bookTitle; }

        public String getBookIsbn() { return bookIsbn; }
        public void setBookIsbn(String bookIsbn) { this.bookIsbn = bookIsbn; }

        public Integer getQuantity() { return quantity; }
        public void setQuantity(Integer quantity) { this.quantity = quantity; }

        public BigDecimal getPrice() { return price; }
        public void setPrice(BigDecimal price) { this.price = price; }

        public BigDecimal getSubtotal() { return subtotal; }
        public void setSubtotal(BigDecimal subtotal) { this.subtotal = subtotal; }
    }
}
