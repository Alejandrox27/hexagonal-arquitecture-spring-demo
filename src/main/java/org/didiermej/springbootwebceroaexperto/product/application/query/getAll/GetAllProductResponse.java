package org.didiermej.springbootwebceroaexperto.product.application.query.getAll;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.springbootwebceroaexperto.product.domain.entity.Product;

import java.util.List;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class GetAllProductResponse {

    private List<Product> products;

}
