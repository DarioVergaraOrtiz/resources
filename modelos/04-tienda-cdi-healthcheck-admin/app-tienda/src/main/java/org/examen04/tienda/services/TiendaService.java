package org.examen04.tienda.services;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import org.examen04.tienda.db.Cliente;
import org.examen04.tienda.db.OrdenCompra;
import org.examen04.tienda.db.Producto;

import java.util.List;

@ApplicationScoped
public class TiendaService {

    public List<Producto> listarProductos() {
        return Producto.listAll();
    }

    @Transactional
    public Producto guardarProducto(Producto producto) {
        producto.persist();
        return producto;
    }

    public List<Cliente> listarClientes() {
        return Cliente.listAll();
    }

    @Transactional
    public Cliente guardarCliente(Cliente cliente) {
        cliente.persist();
        return cliente;
    }

    public List<OrdenCompra> listarOrdenes() {
        return OrdenCompra.listAll();
    }

    @Transactional
    public OrdenCompra crearOrden(OrdenCompra orden) {
        orden.persist();
        return orden;
    }
}
