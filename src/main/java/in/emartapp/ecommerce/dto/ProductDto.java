package in.emartapp.ecommerce.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ProductDto {

    private Long productId;
    private String name;
    private String description;
    private String title;
    private Double unitPrice;
    private String imageUrl;
    private String active;
    private Integer unitsStock;
    private Integer createdBy;
    private Integer updatedBy;
    private LocalDateTime dateCreated;
    private LocalDateTime lastUpdated;
    private Integer categoryId;
}
