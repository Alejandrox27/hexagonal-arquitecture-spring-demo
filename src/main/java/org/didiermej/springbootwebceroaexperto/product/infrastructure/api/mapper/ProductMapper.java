package org.didiermej.springbootwebceroaexperto.product.infrastructure.api.mapper;

import org.didiermej.springbootwebceroaexperto.product.application.command.create.CreateProductRequest;
import org.didiermej.springbootwebceroaexperto.product.application.command.update.UpdateProductRequest;
import org.didiermej.springbootwebceroaexperto.product.domain.entity.Product;
import org.didiermej.springbootwebceroaexperto.product.infrastructure.api.dto.ProductDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

//Spring crea un BIN que genera esto de fondo, en tiempo de compilación, da un aviso de error mientras compila
// si hay una serie de atributos que no funcionan.
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface ProductMapper {
    CreateProductRequest mapToCreateProductRequest(ProductDto productDto);

    UpdateProductRequest mapToUpdateProductRequest(ProductDto productDto);

    ProductDto mapToProduct(Product product);
}
