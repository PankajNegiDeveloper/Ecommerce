package in.emartapp.ecommerce.mapper;

import in.emartapp.ecommerce.dto.UserDto;
import in.emartapp.ecommerce.model.Role;
import in.emartapp.ecommerce.model.User;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class UserMapper {

    private final ModelMapper modelMapper;

    public UserDto toDto(User entity) {
        UserDto dto = modelMapper.map(entity, UserDto.class);
        if (entity.getRoles() != null) {
            dto.setRoleIds(entity.getRoles().stream()
                    .map(Role::getRoleId)
                    .collect(Collectors.toCollection(LinkedHashSet::new)));
        }
        return dto;
    }

    public User toEntity(UserDto dto, Set<Role> roles) {
        User entity = modelMapper.map(dto, User.class);
        entity.setRoles(roles);
        return entity;
    }
}
