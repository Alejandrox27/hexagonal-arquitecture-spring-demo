package org.didiermej.springbootwebceroaexperto.product.application.query.getById;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.springbootwebceroaexperto.product.domain.entity.Product;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class GetProductByIdResponse {

    private Product product;

}
