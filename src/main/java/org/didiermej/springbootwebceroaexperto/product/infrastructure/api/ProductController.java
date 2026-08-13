package org.didiermej.springbootwebceroaexperto.product.infrastructure.api;

import lombok.RequiredArgsConstructor;
import org.didiermej.springbootwebceroaexperto.common.mediator.Mediator;
import org.didiermej.springbootwebceroaexperto.product.application.command.create.CreateProductRequest;
import org.didiermej.springbootwebceroaexperto.product.application.query.getById.GetProductByIdRequest;
import org.didiermej.springbootwebceroaexperto.product.application.query.getById.GetProductByIdResponse;
import org.didiermej.springbootwebceroaexperto.product.domain.Product;
import org.didiermej.springbootwebceroaexperto.product.infrastructure.api.dto.ProductDto;
import org.didiermej.springbootwebceroaexperto.product.infrastructure.api.mapper.ProductMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController implements ProductApi {

    private final Mediator mediator;

    private final ProductMapper productMapper;

    @GetMapping
    public ResponseEntity<List<ProductDto>> getAllProducts(@RequestParam("pageSize") String pageSize) {
        return ResponseEntity.ok(null);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDto> getProductById(@PathVariable Long id) {

        GetProductByIdResponse response = mediator.dispatch(new GetProductByIdRequest(id));

        ProductDto productDto = productMapper.mapToProduct(response.getProduct());

        return ResponseEntity.ok(productDto);
    }

    @PostMapping
    public ResponseEntity<Void> saveProduct(@RequestBody ProductDto productDto) {

        CreateProductRequest request = productMapper.mapToCreateProductRequest(productDto);

        mediator.dispatch(request);

        return ResponseEntity.created(URI.create("api/v1/products/".concat(productDto.getId().toString()))).build();
    }

    @PutMapping("")
    public ResponseEntity<Void> updateProduct(@RequestBody ProductDto productDto) {

        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        return ResponseEntity.noContent().build();
    }

}
