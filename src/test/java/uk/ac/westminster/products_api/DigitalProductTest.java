package uk.ac.westminster.products_api;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DigitalProductTest {

    // ---- price rule (Lecture 2) ----

    @Test
    void shouldUpdatePriceWhenValid() {
        DigitalProduct ebook = new DigitalProduct(1L, "E-book", 9.99, "/dl/1", 4.2);

        ebook.setPrice(7.49);

        assertEquals(7.49, ebook.getPrice(), 0.001);
    }

    @Test
    void shouldRejectNegativePrice() {
        DigitalProduct ebook = new DigitalProduct(1L, "E-book", 9.99, "/dl/1", 4.2);

        assertThrows(IllegalArgumentException.class,
                () -> ebook.setPrice(-0.01));
    }

    // ---- discount rule: accepts 0 to 0.20, rejects anything else ----

    @Test
    void shouldApplyDiscountWhenRateIsOrdinary() {
        DigitalProduct ebook = new DigitalProduct(1L, "E-book", 9.99, "/dl/1", 4.2);

        ebook.applyDiscount(0.10);

        assertEquals(8.991, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldAcceptZeroDiscountWhenRateIsLowerBoundary() {
        DigitalProduct ebook = new DigitalProduct(1L, "E-book", 9.99, "/dl/1", 4.2);

        ebook.applyDiscount(0);

        assertEquals(9.99, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldAcceptTwentyPercentWhenRateIsUpperBoundary() {
        DigitalProduct ebook = new DigitalProduct(1L, "E-book", 9.99, "/dl/1", 4.2);

        ebook.applyDiscount(0.20);

        assertEquals(7.992, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldRejectDiscountWhenRateIsJustAboveMaximum() {
        DigitalProduct ebook = new DigitalProduct(1L, "E-book", 9.99, "/dl/1", 4.2);

        assertThrows(IllegalArgumentException.class,
                () -> ebook.applyDiscount(0.21));
    }

    @Test
    void shouldRejectDiscountWhenRateIsNegative() {
        DigitalProduct ebook = new DigitalProduct(1L, "E-book", 9.99, "/dl/1", 4.2);

        assertThrows(IllegalArgumentException.class,
                () -> ebook.applyDiscount(-0.01));
    }

    @Test
    void shouldKeepPriceWhenDiscountIsRejected() {
        DigitalProduct ebook = new DigitalProduct(1L, "E-book", 9.99, "/dl/1", 4.2);

        assertThrows(IllegalArgumentException.class,
                () -> ebook.applyDiscount(0.21));

        assertEquals(9.99, ebook.getDiscountedPrice(), 0.001);
    }
}
