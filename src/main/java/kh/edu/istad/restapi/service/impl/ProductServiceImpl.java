package kh.edu.istad.restapi.service.impl;

import kh.edu.istad.restapi.dto.ProductResponse;
import kh.edu.istad.restapi.mapper.ProductMapper;
import kh.edu.istad.restapi.model.Product;
import kh.edu.istad.restapi.repository.ProductRepository;
import kh.edu.istad.restapi.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Override
    public List<ProductResponse> findAvailableProducts(Boolean isAvailable, Integer quantity) {
        return productRepository.findAvailableProducts(isAvailable, quantity).stream().map(
                productMapper::mapProductToProductResponse
        ).toList();
    }
}
