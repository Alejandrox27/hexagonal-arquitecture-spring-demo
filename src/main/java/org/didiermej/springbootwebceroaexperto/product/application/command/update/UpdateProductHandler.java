package org.didiermej.springbootwebceroaexperto.product.application.command.update;

import lombok.RequiredArgsConstructor;
import org.didiermej.springbootwebceroaexperto.common.mediator.RequestHandler;
import org.didiermej.springbootwebceroaexperto.product.domain.entity.Product;
import org.didiermej.springbootwebceroaexperto.product.domain.port.ProductRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UpdateProductHandler implements RequestHandler<UpdateProductRequest, Void> {

    private final ProductRepository productRepository;

    @Override
    public Void handle(UpdateProductRequest request) {
        Product product = Product.builder()
                .id(request.getId())
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .image(request.getImage())
                .build();

        productRepository.upsert(product);

        return null;
    }

    @Override
    public Class<UpdateProductRequest> getRequestType() {
        return UpdateProductRequest.class;
    }
}
