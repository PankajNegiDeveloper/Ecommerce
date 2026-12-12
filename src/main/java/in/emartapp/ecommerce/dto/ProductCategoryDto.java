package in.emartapp.ecommerce.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class ProductCategoryDto {

    private Integer categoryId;
    private String categoryName;
    private String categoryDescription;
    private String activeSw;
    private Integer createdBy;
    private Integer updatedBy;
    private LocalDate createdDate;
    private LocalDate updatedDate;
}
