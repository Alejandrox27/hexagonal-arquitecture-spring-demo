package org.didiermej.springbootwebceroaexperto.product.application.query.getAll;

import lombok.RequiredArgsConstructor;
import org.didiermej.springbootwebceroaexperto.common.mediator.RequestHandler;
import org.didiermej.springbootwebceroaexperto.product.application.query.getById.GetProductByIdRequest;
import org.didiermej.springbootwebceroaexperto.product.application.query.getById.GetProductByIdResponse;
import org.didiermej.springbootwebceroaexperto.product.domain.Product;
import org.didiermej.springbootwebceroaexperto.product.domain.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetAllProductHandler implements RequestHandler<GetAllProductRequest, GetAllProductResponse> {

    private final ProductRepository productRepository;

    @Override
    public GetAllProductResponse handle(GetAllProductRequest request) {

        List<Product> products = productRepository.findAll();

        return new GetAllProductResponse(products);
    }

    @Override
    public Class<GetAllProductRequest> getRequestType() {
        return GetAllProductRequest.class;
    }
}
