const inventario = db.getSiblingDB("inventario");
const productos = inventario.productos_practica;
const id = { _id: "cuaderno-a5" };

productos.updateOne(id, {
  $set: {
    nombre: "Cuaderno A5",
    existencias: 30,
    etiquetas: ["papeleria", "oficina"],
    proveedor: { nombre: "Papel Norte", ciudad: "Vigo" }
  }
}, { upsert: true });

printjson(productos.find(
  { etiquetas: "papeleria", "proveedor.ciudad": "Vigo", existencias: { $gte: 10 } },
  { _id: 0, nombre: 1, existencias: 1 }
).sort({ existencias: -1, nombre: 1 }).toArray());

productos.updateOne(id, { $addToSet: { etiquetas: "reciclado" } });
productos.createIndex({ "proveedor.ciudad": 1, existencias: -1 });
printjson(productos.find(
  { "proveedor.ciudad": "Vigo", existencias: { $gte: 10 } }
).sort({ existencias: -1 }).explain("executionStats"));

// Para practicar el borrado en esta colección: productos.deleteOne(id).
