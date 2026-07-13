package com.techpixe.product.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.techpixe.product.dto.request.CreateProductRequestDto;
import com.techpixe.product.dto.request.UpdateProductRequest;
import com.techpixe.product.dto.response.ProductResponse;
import com.techpixe.product.entity.Product;

@Mapper(componentModel = "spring")
public interface ProductMapper {
	
	Product toEntity(CreateProductRequestDto createProductRequestDto);
	
	ProductResponse toDto(Product product);
	
	@BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateProduct(UpdateProductRequest request, @MappingTarget Product product);
	
}
