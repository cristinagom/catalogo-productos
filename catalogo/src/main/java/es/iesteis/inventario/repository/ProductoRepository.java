package es.iesteis.inventario.repository;

import java.util.List;
import es.iesteis.inventario.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
    List<Producto> findByNombreContainingIgnoreCaseOrderByNombreAsc(String nombre);

    @Query("select l from Producto l where l.marca = :marca order by l.nombre")
    List<Producto> buscarPorMarca(@Param("marca") String marca);
}
