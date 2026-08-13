package org.didiermej.springbootwebceroaexperto.product.infrastructure.api;

import org.didiermej.springbootwebceroaexperto.product.infrastructure.api.dto.ProductDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

public interface ProductApi {
    ResponseEntity<List<ProductDto>> getAllProducts(@RequestParam("pageSize") String pageSize);

    ResponseEntity<ProductDto> getProductById(@PathVariable Long id);

    ResponseEntity<Void> saveProduct(@RequestBody ProductDto product);

    ResponseEntity<Void> updateProduct(@RequestBody ProductDto productDto);

    ResponseEntity<Void> deleteProduct(@PathVariable Long id);
}
