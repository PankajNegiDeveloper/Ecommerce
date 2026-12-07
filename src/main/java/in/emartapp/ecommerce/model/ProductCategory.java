package in.emartapp.ecommerce.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "PRODUCT_CATEGORIES")
@Getter
@Setter
public class ProductCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CATEGOTY_DI")
    private Long categoryId;

    @Column(name = "Name")
    private String name;

    @Column(name = "ACTIVE_Switch")
    private Boolean active;

    @OneToMany(mappedBy = "category")
    private List<Product> products = new ArrayList<>();
}
