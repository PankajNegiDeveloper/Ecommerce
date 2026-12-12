package in.emartapp.ecommerce.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderItemDto {

    private Long orderItemId;
    private String imageUrl;
    private Double unitPrice;
    private Integer quantity;
    private Integer productId;
    private Integer orderId;
}
