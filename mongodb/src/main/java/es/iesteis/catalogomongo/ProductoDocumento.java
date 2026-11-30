package es.iesteis.catalogomongo;

import java.util.List;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "productos")
public record ProductoDocumento(
    @Id String id,
    String nombre,
    String marca,
    List<String> etiquetas
) {}
