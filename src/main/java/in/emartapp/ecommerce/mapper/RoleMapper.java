package in.emartapp.ecommerce.mapper;

import in.emartapp.ecommerce.dto.RoleDto;
import in.emartapp.ecommerce.model.Role;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RoleMapper {

    private final ModelMapper modelMapper;

    public RoleDto toDto(Role entity) {
        return modelMapper.map(entity, RoleDto.class);
    }

    public Role toEntity(RoleDto dto) {
        return modelMapper.map(dto, Role.class);
    }
}
