package es.iesteis.inventario.controller;

import es.iesteis.inventario.dto.ProductoEntrada;
import es.iesteis.inventario.dto.ProductoSalida;
import es.iesteis.inventario.service.CatalogoService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
@RequestMapping("/api/productos")
public class ProductoApi {
    private final CatalogoService catalogo;

    public ProductoApi(CatalogoService catalogo) {
        this.catalogo = catalogo;
    }

    @GetMapping
    public List<ProductoSalida> listar(@RequestParam(defaultValue = "") String nombre) {
        return catalogo.listar(nombre);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoSalida> obtener(@PathVariable Long id) {
        return ResponseEntity.of(catalogo.buscar(id));
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ProductoSalida> crear(@Valid @RequestBody ProductoEntrada entrada) {
        var producto = catalogo.crear(entrada);
        var ubicacion = ServletUriComponentsBuilder.fromCurrentRequestUri()
            .path("/{id}").buildAndExpand(producto.id()).toUri();
        return ResponseEntity.created(ubicacion).body(producto);
    }
}
