package org.didiermej.springbootwebceroaexperto.product.application.command.delete;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.springbootwebceroaexperto.common.mediator.Request;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DeleteProductRequest implements Request<Void> {

    private Long id;

}
