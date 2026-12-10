package kh.edu.istad.restapi.controller;

import kh.edu.istad.restapi.dto.ProductResponse;
import kh.edu.istad.restapi.model.Product;
import kh.edu.istad.restapi.model.User;
import kh.edu.istad.restapi.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;
    @GetMapping("/available-products")
    public List<ProductResponse> findAvailableProducts(@RequestParam(defaultValue = "0") Boolean isAvailable,
                                                       @RequestParam( defaultValue = "10") Integer qty){
        return productService.findAvailableProducts(isAvailable, qty);
    }
}
