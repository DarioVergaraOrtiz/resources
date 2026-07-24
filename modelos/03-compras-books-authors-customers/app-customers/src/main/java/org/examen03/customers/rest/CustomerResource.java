package org.examen03.customers.rest;

import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.examen03.customers.clients.AuthorRestClient;
import org.examen03.customers.clients.BookRestClient;
import org.examen03.customers.db.Customer;
import org.examen03.customers.db.LineItem;
import org.examen03.customers.db.PurchaseOrder;
import org.examen03.customers.dtos.AuthorDto;
import org.examen03.customers.dtos.BookDetailDto;
import org.examen03.customers.dtos.BookDto;
import org.examen03.customers.dtos.OrderDetailDto;

import java.util.ArrayList;
import java.util.List;

@Path("/customers")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CustomerResource {

    @Inject
    @RestClient
    BookRestClient bookRestClient;

    @Inject
    @RestClient
    AuthorRestClient authorRestClient;

    @GET
    public List<Customer> getAllCustomers() {
        return Customer.listAll();
    }

    @POST
    @Transactional
    public Response createCustomer(Customer customer) {
        if (customer.getOrders() != null) {
            for (PurchaseOrder order : customer.getOrders()) {
                order.setCustomer(customer);
                if (order.getLineItems() != null) {
                    for (LineItem item : order.getLineItems()) {
                        item.setPurchaseOrder(order);
                    }
                }
            }
        }
        customer.persist();
        return Response.status(Response.Status.CREATED).entity(customer).build();
    }

    @GET
    @Path("/{id}/orders")
    public Response getOrdersByCustomer(@PathParam("id") Long customerId) {
        Customer customer = Customer.findById(customerId);
        if (customer == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        List<PurchaseOrder> orders = PurchaseOrder.list("customer.id", customerId);
        return Response.ok(orders).build();
    }

    @GET
    @Path("/orders/{orderId}/detail")
    public Response getOrderDetail(@PathParam("orderId") Long orderId) {
        PurchaseOrder order = PurchaseOrder.findById(orderId);
        if (order == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Orden de compra #" + orderId + " no encontrada.")
                    .build();
        }

        Customer customer = order.getCustomer();
        List<BookDetailDto> bookDetails = new ArrayList<>();

        if (order.getLineItems() != null) {
            for (LineItem item : order.getLineItems()) {
                BookDto book = bookRestClient.getBookByIsbn(item.getBookIsbn());
                List<AuthorDto> authors = authorRestClient.findByBookIsbn(item.getBookIsbn());

                String authorName = (authors != null && !authors.isEmpty()) ? authors.get(0).getName() : "Sin Autor";

                BookDetailDto detail = BookDetailDto.builder()
                        .isbn(item.getBookIsbn())
                        .title(book != null ? book.getTitle() : "Título Desconocido")
                        .price(book != null ? book.getPrice() : null)
                        .authorName(authorName)
                        .quantity(item.getQuantity())
                        .build();

                bookDetails.add(detail);
            }
        }

        OrderDetailDto dto = OrderDetailDto.builder()
                .orderId(order.getId())
                .customerName(customer != null ? customer.getName() : "Desconocido")
                .customerEmail(customer != null ? customer.getEmail() : "N/A")
                .placedon(order.getPlacedon())
                .total(order.getTotal())
                .books(bookDetails)
                .build();

        return Response.ok(dto).build();
    }

    @GET
    @Path("/ping")
    public String ping() {
        return "OK";
    }
}
