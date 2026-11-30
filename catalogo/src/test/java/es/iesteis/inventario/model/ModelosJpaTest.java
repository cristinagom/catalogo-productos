package es.iesteis.inventario.model;

import org.junit.jupiter.api.Test;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.test.context.TestConstructor;
import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@TestConstructor(autowireMode = TestConstructor.AutowireMode.ALL)
class ModelosJpaTest {
    private final TestEntityManager em;

    ModelosJpaTest(TestEntityManager em) {
        this.em = em;
    }

    @Test
    void guardaLaRelacionConElFabricanteYLaTablaIntermedia() {
        var fabricante = em.persist(new Fabricante("Papel Norte"));
        var papeleria = em.persist(new Categoria("Papelería"));
        var producto = fabricante.incorporar("Cuaderno A5");
        producto.clasificar(papeleria);
        em.persistAndFlush(producto);
        em.clear();

        var nombres = em.getEntityManager().createQuery("""
            select categoria.nombre
            from Fabricante fabricante
            join fabricante.productos producto
            join producto.categorias categoria
            where producto.nombre = :nombre
            """, String.class).setParameter("nombre", "Cuaderno A5").getResultList();

        assertThat(nombres).containsExactly("Papelería");
    }

    @Test
    void consultaJuntosLosProductosFisicosYDigitales() {
        em.persist(new ProductoFisico(1L, "Cuaderno A5", 220));
        em.persistAndFlush(new ProductoDigital(2L, "Plantilla de inventario", "XLSX"));
        em.clear();

        var materiales = em.getEntityManager()
            .createQuery("select m from MaterialCatalogo m order by m.id", MaterialCatalogo.class)
            .getResultList();

        assertThat(materiales).hasSize(2);
        assertThat(materiales.get(0)).isInstanceOf(ProductoFisico.class);
        assertThat(materiales.get(1)).isInstanceOf(ProductoDigital.class);
    }
}
