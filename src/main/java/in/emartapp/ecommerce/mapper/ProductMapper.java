package in.emartapp.ecommerce.mapper;

import in.emartapp.ecommerce.dto.ProductDto;
import in.emartapp.ecommerce.model.Product;
import in.emartapp.ecommerce.model.ProductCategory;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProductMapper {

    private final ModelMapper modelMapper;

    public ProductDto toDto(Product entity) {
        ProductDto dto = modelMapper.map(entity, ProductDto.class);
        ProductCategory category = entity.getCategory();
        dto.setCategoryId(category == null ? null : category.getCategoryId());
        return dto;
    }

    public Product toEntity(ProductDto dto, ProductCategory category) {
        Product entity = modelMapper.map(dto, Product.class);
        entity.setCategory(category);
        return entity;
    }
}
