package org.didiermej.springbootwebceroaexperto.product.infrastructure.api;

import org.didiermej.springbootwebceroaexperto.product.infrastructure.api.dto.CreateProductDto;
import org.didiermej.springbootwebceroaexperto.product.infrastructure.api.dto.ProductDto;
import org.didiermej.springbootwebceroaexperto.product.infrastructure.api.dto.UpdateProductDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

public interface ProductApi {
    ResponseEntity<List<ProductDto>> getAllProducts();

    ResponseEntity<ProductDto> getProductById(@PathVariable Long id);

    ResponseEntity<Void> saveProduct(@RequestBody CreateProductDto product);

    ResponseEntity<Void> updateProduct(@RequestBody UpdateProductDto productDto);

    ResponseEntity<Void> deleteProduct(@PathVariable Long id);
}
