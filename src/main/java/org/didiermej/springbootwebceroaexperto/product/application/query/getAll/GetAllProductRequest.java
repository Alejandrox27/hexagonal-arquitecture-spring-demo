package org.didiermej.springbootwebceroaexperto.product.application.query.getAll;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.springbootwebceroaexperto.common.mediator.Request;
import org.didiermej.springbootwebceroaexperto.product.application.query.getById.GetProductByIdResponse;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GetAllProductRequest implements Request<GetAllProductResponse> {
}
