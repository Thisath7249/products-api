# Product hierarchy (Tutorial 4)

```mermaid
classDiagram
    class Product {
        - Long id
        - String name
        - double price
        + getName() String
        + getPrice() double
    }

    class DigitalProduct {
        - String downloadUrl
        - double fileSizeMB
        + getDownloadUrl() String
    }

    class PhysicalProduct {
        - double weightKg
        - String dimensions
        + getWeightKg() double
    }

    Product <|-- DigitalProduct
    Product <|-- PhysicalProduct
```

The hollow triangle sits at the parent end (Product). Neither child repeats id, name or price, because they inherit them.
