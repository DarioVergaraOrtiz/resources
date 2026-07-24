package rest;

import clients.BookFeignClient;
import db.Customer;
import db.PurchaseOrder;
import db.PurchaseOrderDetail;
import dtos.BookDto;
import dtos.FichaCompraDto;
import repos.CustomerRepository;
import repos.PurchaseOrderRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/orders")
public class PurchaseOrderController {

    private final PurchaseOrderRepository purchaseOrderRepository;
    private final CustomerRepository customerRepository;
    private final BookFeignClient bookFeignClient;

    public PurchaseOrderController(PurchaseOrderRepository purchaseOrderRepository, CustomerRepository customerRepository, BookFeignClient bookFeignClient) {
        this.purchaseOrderRepository = purchaseOrderRepository;
        this.customerRepository = customerRepository;
        this.bookFeignClient = bookFeignClient;
    }

    @GetMapping
    public List<PurchaseOrder> getAll() {
        return purchaseOrderRepository.findAll();
    }

    @GetMapping("/{id}/ficha")
    public ResponseEntity<FichaCompraDto> getFichaById(@PathVariable Long id) {
        return purchaseOrderRepository.findById(id)
                .map(order -> {
                    Customer customer = customerRepository.findById(order.getCustomerId()).orElse(null);

                    List<FichaCompraDto.DetalleItemDto> items = new ArrayList<>();
                    if (order.getDetails() != null) {
                        for (PurchaseOrderDetail detail : order.getDetails()) {
                            BookDto book = null;
                            try {
                                book = bookFeignClient.getById(detail.getBookId());
                            } catch (Exception ignored) {}

                            BigDecimal subtotal = detail.getPrice().multiply(BigDecimal.valueOf(detail.getQuantity()));

                            items.add(new FichaCompraDto.DetalleItemDto(
                                    detail.getBookId(),
                                    book != null ? book.getTitle() : "Libro No Disponible",
                                    book != null ? book.getIsbn() : "N/A",
                                    detail.getQuantity(),
                                    detail.getPrice(),
                                    subtotal
                            ));
                        }
                    }

                    FichaCompraDto ficha = new FichaCompraDto(
                            order.getId(),
                            order.getOrderDate(),
                            order.getTotalAmount(),
                            customer != null ? customer.getName() : "Cliente Desconocido",
                            customer != null ? customer.getEmail() : "N/A",
                            items
                    );

                    return ResponseEntity.ok(ficha);
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<PurchaseOrder> create(@RequestBody PurchaseOrder order) {
        if (order.getOrderDate() == null) {
            order.setOrderDate(LocalDateTime.now());
        }

        if (order.getDetails() != null) {
            BigDecimal total = BigDecimal.ZERO;
            for (PurchaseOrderDetail detail : order.getDetails()) {
                detail.setPurchaseOrder(order);
                if (detail.getPrice() != null && detail.getQuantity() != null) {
                    total = total.add(detail.getPrice().multiply(BigDecimal.valueOf(detail.getQuantity())));
                }
            }
            order.setTotalAmount(total);
        }

        PurchaseOrder saved = purchaseOrderRepository.save(order);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
}
