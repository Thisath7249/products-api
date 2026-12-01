# Layers and the repository (Tutorial 7)

```mermaid
classDiagram
    class ProductController {
        - ProductService productService
        + getAllProducts() List~Product~
    }

    class ProductService {
        - ProductRepository repository
        + findById(Long id) Product
    }

    class ProductRepository {
        <<interface>>
        + findAll() List~Product~
        + findById(Long id) Optional~Product~
        + save(Product product) Product
        + delete(Long id) void
    }

    class InMemoryProductRepository {
        - Map~Long, Product~ store
        - Long nextId
    }

    ProductRepository <|.. InMemoryProductRepository
    ProductController ..> ProductService
    ProductService ..> ProductRepository
```

Dashed triangle arrow: InMemoryProductRepository implements the interface. Dotted arrows: uses. ProductService points at the interface, not at the in-memory class.
