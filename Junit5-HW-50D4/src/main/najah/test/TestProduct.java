package main.najah.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.Timeout;


import main.najah.code.Product;

@DisplayName(" Tests Product ")
public class TestProduct {
    Product p;

	@BeforeEach
	void setUp() throws Exception {}

	

	  @Test
	    @DisplayName("Test Valid Product ")
	    void TC_Valid1_Product() {
	        p = new Product("Laptop", 100);
	        assertEquals("Laptop", p.getName());
	        assertEquals(100.0, p.getPrice());
	    }

	    @Test
	    @DisplayName("Test Invalid Product ")
	    void TC_Invalid1_Product() {
	        assertThrows(IllegalArgumentException.class, () -> new Product("Laptop", -50));
	    }
	    
	    @Test
	    @DisplayName("Test Valid Discount")
	    void TC_Valid1_ApplyDiscount() {
	        p = new Product("Laptop", 100);
	        p.applyDiscount(30);
	        assertEquals(30, p.getDiscount());
	    }
	    
	    @Test
	    @DisplayName("Test Invalid Discount")
	    void TC_Invalid1_ApplyDiscount() {
	        p = new Product("Laptop", 100);
	        assertThrows(IllegalArgumentException.class, () -> p.applyDiscount(60));
	    }
	    
	    @Test
	    @DisplayName("Test Invalid Negative Discount")
	    void TC_Invalid2_ApplyDiscount() {
	        p = new Product("Laptop", 100);
	        assertThrows(IllegalArgumentException.class, () -> p.applyDiscount(-5));
	    }
	    
	    @Test
	    @DisplayName("Test Final Price")
	    void TC_Valid1_FinalPrice() {
	        p = new Product("Laptop", 100);
	        p.applyDiscount(20);
	        assertEquals(80.0, p.getFinalPrice());
	    }
	    
	    @ParameterizedTest
	    @CsvSource({
	        "100, 10, 90.0",
	        "200, 25, 150.0",
	        "80, 50, 40.0"
	    })
	    @DisplayName("Test Valid Final Price Parameterized")
	    void TC_Valid5_FinalPriceParameterized(double price, double discount, double expectedFinalPrice) {
	        p = new Product("Laptop", price);
	        p.applyDiscount(discount);
	        assertEquals(expectedFinalPrice, p.getFinalPrice());
	    }
	    
	    @Test
	    @Timeout(value = 1, unit = TimeUnit.SECONDS)
	    @DisplayName("Test Final Price Timeout")
	    void TC_Valid6_FinalPriceTimeout() {
	        p = new Product("Laptop", 100);
	        p.applyDiscount(20);
	        assertEquals(80.0, p.getFinalPrice());
	    }
	  
}

