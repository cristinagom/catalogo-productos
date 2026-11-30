package es.iesteis.catalogo.service;

public class ProductoNoEncontradoException extends RuntimeException {
    public ProductoNoEncontradoException(long id) {
        super("No existe el producto " + id);
    }
}
