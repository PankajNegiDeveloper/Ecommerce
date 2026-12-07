package in.emartapp.ecommerce.repository;

import in.emartapp.ecommerce.model.ShippingAddress;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShippingAddressRepository extends JpaRepository<ShippingAddress, Long> {
}
