package ru.netology.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.netology.repository.ProductRepository;


@RestController
@RequestMapping("/products")
public class ProductController {


    private final ProductRepository repository;


    public ProductController(ProductRepository repository) {
        this.repository = repository;
    }


    @GetMapping("/fetch-product")
    public String fetchProduct(
            @RequestParam String name
    ) {

        return repository.getProductName(name);
    }
}