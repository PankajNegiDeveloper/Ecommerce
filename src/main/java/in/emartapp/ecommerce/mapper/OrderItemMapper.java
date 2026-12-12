package in.emartapp.ecommerce.mapper;

import in.emartapp.ecommerce.dto.OrderItemDto;
import in.emartapp.ecommerce.model.Order;
import in.emartapp.ecommerce.model.OrderItem;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrderItemMapper {

    private final ModelMapper modelMapper;

    public OrderItemDto toDto(OrderItem entity) {
        OrderItemDto dto = modelMapper.map(entity, OrderItemDto.class);
        Order order = entity.getOrder();
        dto.setOrderId(order == null ? null : order.getOrderId());
        return dto;
    }

    public OrderItem toEntity(OrderItemDto dto, Order order) {
        OrderItem entity = modelMapper.map(dto, OrderItem.class);
        entity.setOrder(order);
        return entity;
    }
}
