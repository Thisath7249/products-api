package uk.ac.westminster.products_api;

// A PhysicalProduct IS-A Product because it has an id, a name and a price like every other product, and can be used anywhere a Product is expected.
// A ShoppingCart would NOT pass this test: a cart HAS products (it contains them), it is not itself a kind of product.
public class PhysicalProduct extends Product {

    private double weightKg;
    private String dimensions;

    // no-arg constructor for Jackson
    public PhysicalProduct() {
    }

    public PhysicalProduct(Long id, String name, double price,
                           double weightKg, String dimensions) {
        super(id, name, price);   // MUST be the first statement
        this.weightKg = weightKg;
        this.dimensions = dimensions;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public String getDimensions() {
        return dimensions;
    }
}
