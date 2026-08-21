package org.didiermej.springbootwebceroaexperto.product.application.query.getById;

import org.didiermej.springbootwebceroaexperto.product.domain.entity.Product;
import org.didiermej.springbootwebceroaexperto.product.domain.exception.ProductNotFoundException;
import org.didiermej.springbootwebceroaexperto.product.domain.port.ProductRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class GetProductByIdHandlerTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private GetProductByIdHandler getProductByIdHandler;

    @Test
    @DisplayName("Should return product response when product exists by ID")
    void handle_WhenProductExists_ShouldReturnProductResponse() {
        // Arrange (Preparación)
        Long productId = 1L;
        Product mockProduct = Product.builder()
                .id(productId)
                .name("Laptop Gamer")
                .description("Laptop potente para desarrollo")
                .price(1200.0)
                .image("laptop.png")
                .build();

        GetProductByIdRequest request = new GetProductByIdRequest(productId);

        when(productRepository.findById(productId)).thenReturn(Optional.of(mockProduct));

        // Act (Ejecución)
        GetProductByIdResponse response = getProductByIdHandler.handle(request);

        // Assert (Verificaciones)
        assertNotNull(response);
        assertNotNull(response.getProduct());
        assertEquals(productId, response.getProduct().getId());
        assertEquals("Laptop Gamer", response.getProduct().getName());
        assertEquals(1200.0, response.getProduct().getPrice());

        verify(productRepository, times(1)).findById(productId);
    }

    @Test
    @DisplayName("Should throw ProductNotFoundException when product does not exist by ID")
    void handle_WhenProductDoesNotExist_ShouldThrowProductNotFoundException() {
        // Arrange (Preparación)
        Long nonExistentId = 99L;
        GetProductByIdRequest request = new GetProductByIdRequest(nonExistentId);

        when(productRepository.findById(nonExistentId)).thenReturn(Optional.empty());

        // Act & Assert (Ejecución y Verificación de Excepción)
        ProductNotFoundException exception = assertThrows(
                ProductNotFoundException.class,
                () -> getProductByIdHandler.handle(request)
        );

        assertEquals("The product with id 99 was not found", exception.getMessage());
        verify(productRepository, times(1)).findById(nonExistentId);
    }

    @Test
    @DisplayName("Should return correct request class type")
    void getRequestType_ShouldReturnGetProductByIdRequestClass() {
        // Act & Assert
        assertEquals(GetProductByIdRequest.class, getProductByIdHandler.getRequestType());
    }
}