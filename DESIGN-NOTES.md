# Design notes - Tutorial 7

ProductService now depends on the ProductRepository interface instead of owning a list, so storage and business rules are separated (separation of concerns and dependency inversion), and all storage lives only in InMemoryProductRepository.java.

Because ProductService receives its repository through its constructor, a test can now write new ProductService(mockRepository) and check that findById throws ProductNotFoundException without starting Spring, which was impossible when the list was built inside the service.

Moving to a database would mean adding one new class that implements ProductRepository and changing no lines in ProductService or ProductController, while the endpoints, the exception handler and the Product classes would stay exactly as they are.
