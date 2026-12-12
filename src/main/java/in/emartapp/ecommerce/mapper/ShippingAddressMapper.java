package in.emartapp.ecommerce.mapper;

import in.emartapp.ecommerce.dto.ShippingAddressDto;
import in.emartapp.ecommerce.model.ShippingAddress;
import in.emartapp.ecommerce.model.User;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ShippingAddressMapper {

    private final ModelMapper modelMapper;

    public ShippingAddressDto toDto(ShippingAddress entity) {
        return modelMapper.map(entity, ShippingAddressDto.class);
    }

    public ShippingAddress toEntity(ShippingAddressDto dto, User user) {
        return modelMapper.map(dto, ShippingAddress.class);
    }
}
