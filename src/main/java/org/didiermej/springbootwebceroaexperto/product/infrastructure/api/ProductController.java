package org.didiermej.springbootwebceroaexperto.product.infrastructure.api;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.didiermej.springbootwebceroaexperto.common.mediator.Mediator;
import org.didiermej.springbootwebceroaexperto.product.application.command.create.CreateProductRequest;
import org.didiermej.springbootwebceroaexperto.product.application.command.delete.DeleteProductRequest;
import org.didiermej.springbootwebceroaexperto.product.application.command.update.UpdateProductRequest;
import org.didiermej.springbootwebceroaexperto.product.application.query.getAll.GetAllProductRequest;
import org.didiermej.springbootwebceroaexperto.product.application.query.getAll.GetAllProductResponse;
import org.didiermej.springbootwebceroaexperto.product.application.query.getById.GetProductByIdRequest;
import org.didiermej.springbootwebceroaexperto.product.application.query.getById.GetProductByIdResponse;
import org.didiermej.springbootwebceroaexperto.product.infrastructure.api.dto.CreateProductDto;
import org.didiermej.springbootwebceroaexperto.product.infrastructure.api.dto.ProductDto;
import org.didiermej.springbootwebceroaexperto.product.infrastructure.api.dto.UpdateProductDto;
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
    public ResponseEntity<List<ProductDto>> getAllProducts() {
        GetAllProductResponse response = mediator.dispatch(new GetAllProductRequest());

        List<ProductDto> productDtos = response.getProducts().stream().map(productMapper::mapToProduct).toList();

        return ResponseEntity.ok(productDtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDto> getProductById(@PathVariable Long id) {

        GetProductByIdResponse response = mediator.dispatch(new GetProductByIdRequest(id));

        ProductDto productDto = productMapper.mapToProduct(response.getProduct());

        return ResponseEntity.ok(productDto);
    }

    @PostMapping
    public ResponseEntity<Void> saveProduct(@ModelAttribute @Valid CreateProductDto createProductDto) {

        CreateProductRequest request = productMapper.mapToCreateProductRequest(createProductDto);

        mediator.dispatch(request);

        return ResponseEntity.created(URI.create("api/v1/products/".concat(createProductDto.getId().toString()))).build();
    }

    @PutMapping("")
    public ResponseEntity<Void> updateProduct(@ModelAttribute @Valid UpdateProductDto updateProductDto) {

        UpdateProductRequest request = productMapper.mapToUpdateProductRequest(updateProductDto);

        mediator.dispatch(request);

        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        mediator.dispatchAsync(new DeleteProductRequest(id));

        return ResponseEntity.noContent().build();
    }

}
