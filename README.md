# TechTitans

Tienda online de componentes de PC. La hicimos entre cuatro personas, en enero y febrero de 2023, como proyecto final de un bootcamp.

## Qué tiene

- Catálogo de productos y vista de detalle
- Carrito de compras
- Registro, inicio de sesión y datos de la cuenta
- Pago con tarjeta y comprobante en PDF
- Panel para cargar productos

## Mi parte

El checkout, el pago y el comprobante en PDF. El pago se conectaba con mi [HomeBanking](https://github.com/Brf93/homeBankingJava), que validaba la tarjeta y registraba el débito.

## Tecnologías

Java 11, Spring Boot 2.7, Spring Security, JPA, H2, Vue, HTML y CSS.

## Cómo levantarlo

Con Java 11:

```bash
sh gradlew bootRun
```

En Windows: `gradlew.bat bootRun`.

Después abrir `http://localhost:8080/web/index.html`.

Arranca con un catálogo de 30 productos de ejemplo, con marcas inventadas. Salen de `src/main/resources/data/products.json`.

## Estado

Proyecto terminado, sin mantenimiento. El pago no se puede completar hoy, porque el HomeBanking ya no está publicado.
