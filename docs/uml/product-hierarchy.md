# Product hierarchy (Tutorial 5)

```mermaid
classDiagram
    class Product {
        <<abstract>>
        - Long id
        - String name
        - double price
        + getSummary()* String
        + getName() String
        + getPrice() double
    }

    class Discountable {
        <<interface>>
        + applyDiscount(double rate) void
        + getDiscountedPrice() double
    }

    class DigitalProduct {
        - String downloadUrl
        - double fileSizeMB
        + getSummary() String
        + applyDiscount(double rate) void
    }

    class PhysicalProduct {
        - double weightKg
        - String dimensions
        + getSummary() String
        + applyDiscount(double rate) void
    }

    Product <|-- DigitalProduct
    Product <|-- PhysicalProduct
    Discountable <|.. DigitalProduct
    Discountable <|.. PhysicalProduct
```

Solid arrows (`<|--`) mean extends. Dashed arrows (`<|..`) mean implements. Product is abstract, so its name and getSummary() are shown in italics. Neither subclass repeats id, name or price.
