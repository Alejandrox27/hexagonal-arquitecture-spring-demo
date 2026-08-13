package org.didiermej.springbootwebceroaexperto.product.application.query.getById;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.springbootwebceroaexperto.common.mediator.Request;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GetProductByIdRequest implements Request<GetProductByIdResponse> {

    private Long id;

}
