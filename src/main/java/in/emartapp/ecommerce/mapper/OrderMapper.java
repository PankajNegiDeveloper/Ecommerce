package in.emartapp.ecommerce.mapper;

import in.emartapp.ecommerce.dto.OrderDto;
import in.emartapp.ecommerce.model.Order;
import in.emartapp.ecommerce.model.ShippingAddress;
import in.emartapp.ecommerce.model.User;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrderMapper {

    private final ModelMapper modelMapper;

    public OrderDto toDto(Order entity) {
        OrderDto dto = modelMapper.map(entity, OrderDto.class);
        User user = entity.getUser();
        dto.setUserId(user == null ? null : user.getUserId());
        ShippingAddress shippingAddress = entity.getShippingAddress();
        dto.setAddressId(shippingAddress == null ? null : shippingAddress.getAddressId());
        return dto;
    }

    public Order toEntity(OrderDto dto, User user, ShippingAddress shippingAddress) {
        Order entity = modelMapper.map(dto, Order.class);
        entity.setUser(user);
        entity.setShippingAddress(shippingAddress);
        return entity;
    }
}
