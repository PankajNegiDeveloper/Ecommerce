package in.emartapp.ecommerce.repository;

import in.emartapp.ecommerce.model.ProductCategory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductCategoryRepository extends JpaRepository<ProductCategory, Long> {
}
