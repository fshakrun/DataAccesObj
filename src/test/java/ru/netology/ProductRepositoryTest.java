package ru.netology;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import ru.netology.repository.ProductRepository;

import static org.junit.jupiter.api.Assertions.*;


@SpringBootTest
class ProductRepositoryTest {


    @Autowired
    private ProductRepository repository;


    @Test
    void shouldReturnProductByName() {

        String product =
                repository.getProductName("Alexey");

        assertEquals(
                "Laptop",
                product
        );
    }
}