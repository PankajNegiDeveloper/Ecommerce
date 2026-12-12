package in.emartapp.ecommerce.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
public class UserDto {

    private Integer userId;
    private String name;
    private String email;
    private Long phno;
    private String activeSw;
    private LocalDate createdDate;
    private LocalDate updatedDate;
    private Set<Long> roleIds = new LinkedHashSet<>();
}
