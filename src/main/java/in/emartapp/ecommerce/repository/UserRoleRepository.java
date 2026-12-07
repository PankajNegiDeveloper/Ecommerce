package in.emartapp.ecommerce.repository;

import in.emartapp.ecommerce.model.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRoleRepository extends JpaRepository<UserRole, Long> {
}
