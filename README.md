# TechTitans

Tienda online de componentes de PC. La hicimos entre cuatro personas, en enero y febrero de 2023, como proyecto final de un bootcamp.

## Qué tiene

- Catálogo de productos y vista de detalle
- Carrito de compras
- Registro, inicio de sesión y datos de la cuenta
- Pago con tarjeta y comprobante en PDF
- Panel para cargar productos

## Mi parte

El checkout, el pago y el comprobante en PDF. El pago se conecta con mi [HomeBanking](https://github.com/Brf93/homeBankingJava), que valida la tarjeta y registra el débito.

## Tecnologías

Java 11, Spring Boot 2.7, Spring Security, JPA, H2, Vue, HTML y CSS.

## Cómo levantarlo

Con Java 11:

```bash
sh gradlew bootRun
```

En Windows: `gradlew.bat bootRun`.

Después abrir `http://localhost:8080/web/index.html`.

Arranca con un catálogo de 26 productos, que se carga desde `src/main/resources/data/products.json`. El stock es de ejemplo y los precios son orientativos: parte sale de [PC Part Dataset](https://github.com/docyx/pc-part-dataset) (licencia MIT). Las fotos son de Wikimedia Commons, con [autores y licencias acá](src/main/resources/static/web/images/products/CREDITS.md).

## Estado

Proyecto terminado, sin mantenimiento. Está en línea en [techtitans.rcoleman.tech](https://techtitans.rcoleman.tech/). El pago se cobra en el [HomeBanking](https://homebanking.rcoleman.tech/), con una tarjeta creada ahí.
