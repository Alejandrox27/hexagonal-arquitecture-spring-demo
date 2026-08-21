package org.didiermej.springbootwebceroaexperto.product.application.query.getAll;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.didiermej.springbootwebceroaexperto.common.mediator.RequestHandler;
import org.didiermej.springbootwebceroaexperto.product.domain.entity.Product;
import org.didiermej.springbootwebceroaexperto.product.domain.port.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class GetAllProductHandler implements RequestHandler<GetAllProductRequest, GetAllProductResponse> {

    private final ProductRepository productRepository;

    @Override
    public GetAllProductResponse handle(GetAllProductRequest request) {
        log.info("Getting all products");

        List<Product> products = productRepository.findAll();

        log.info("Returning all products");

        return new GetAllProductResponse(products);
    }

    @Override
    public Class<GetAllProductRequest> getRequestType() {
        return GetAllProductRequest.class;
    }
}
