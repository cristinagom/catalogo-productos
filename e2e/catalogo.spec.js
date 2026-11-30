const { expect, test } = require('@playwright/test');

test('guarda un producto y permite buscarlo en el catálogo', async ({ page }) => {
  await page.goto('/productos/nuevo');
  await page.getByLabel('Nombre', { exact: true }).fill('Cuaderno de prácticas');
  await page.getByLabel('Marca', { exact: true }).fill('Papel Norte');
  await page.getByRole('button', { name: 'Guardar producto' }).click();
  await expect(page.getByRole('status')).toHaveText('Producto guardado: Cuaderno de prácticas');

  await page.getByLabel('Nombre del producto').fill('prácticas');
  await page.getByRole('button', { name: 'Buscar' }).click();
  await expect(page.getByRole('row', { name: 'Cuaderno de prácticas Papel Norte' })).toBeVisible();
});

test('muestra los dos mensajes de validación del formulario', async ({ page }) => {
  await page.goto('/productos/nuevo');
  await page.getByRole('button', { name: 'Guardar producto' }).click();
  await expect(page.getByText('Escribe un nombre')).toBeVisible();
  await expect(page.getByText('Escribe una marca')).toBeVisible();
});

test('consulta un alta REST desde el recurso creado y GraphQL', async ({ request }) => {
  const entrada = { nombre: 'Carpeta REST', marca: 'Trazo Sur' };
  const alta = await request.post('/api/productos', { data: entrada });
  expect(alta.status()).toBe(201);

  const detalle = await request.get(alta.headers().location);
  await expect(detalle).toBeOK();
  const producto = await detalle.json();
  expect(producto).toMatchObject(entrada);

  const consulta = await request.post('/graphql', {
    data: { query: '{ productos(nombre: "Carpeta REST") { nombre marca } }' }
  });
  await expect(consulta).toBeOK();
  expect(await consulta.json()).toEqual({ data: { productos: [entrada] } });

  const openapi = await request.get('/v3/api-docs');
  await expect(openapi).toBeOK();
  expect((await openapi.json()).paths['/api/productos']).toHaveProperty('post');
});
