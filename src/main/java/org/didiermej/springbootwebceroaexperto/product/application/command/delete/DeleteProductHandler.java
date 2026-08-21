package org.didiermej.springbootwebceroaexperto.product.application.command.delete;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.didiermej.springbootwebceroaexperto.common.mediator.RequestHandler;
import org.didiermej.springbootwebceroaexperto.product.domain.port.ProductRepository;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class DeleteProductHandler implements RequestHandler<DeleteProductRequest, Void> {

    private final ProductRepository productRepository;

    @Override
    public Void handle(DeleteProductRequest request) {
        log.info("Deleting product with id {}", request.getId());

        System.out.println("Eliminando producto con id " + request.getId() + " ...");

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        productRepository.deleteById(request.getId());

        log.info("Deleted product with id {}", request.getId());

        return null;
    }

    @Override
    public Class<DeleteProductRequest> getRequestType() {
        return DeleteProductRequest.class;
    }
}
