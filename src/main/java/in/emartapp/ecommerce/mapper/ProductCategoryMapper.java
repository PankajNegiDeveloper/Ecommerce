package in.emartapp.ecommerce.mapper;

import in.emartapp.ecommerce.dto.ProductCategoryDto;
import in.emartapp.ecommerce.model.ProductCategory;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProductCategoryMapper {

    private final ModelMapper modelMapper;

    public ProductCategoryDto toDto(ProductCategory entity) {
        return modelMapper.map(entity, ProductCategoryDto.class);
    }

    public ProductCategory toEntity(ProductCategoryDto dto) {
        return modelMapper.map(dto, ProductCategory.class);
    }
}
