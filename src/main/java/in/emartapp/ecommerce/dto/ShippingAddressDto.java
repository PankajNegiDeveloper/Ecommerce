package in.emartapp.ecommerce.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ShippingAddressDto {

    private Long addressId;
    private String houseNum;
    private String city;
    private String state;
    private String zipcode;
    private String country;
    private String addressType;
    private String activeSw;
    private Integer userId;
}
