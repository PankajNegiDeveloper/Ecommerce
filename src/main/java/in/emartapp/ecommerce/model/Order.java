package in.emartapp.ecommerce.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity(name = "PurchaseOrder")
@Table(name = "ORDERS")
@Getter
@Setter
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Order_id")
    private Long orderId;

    @Column(name = "Order_track_no")
    private String orderTrackNo;

    @Column(name = "Order_total_price", precision = 19, scale = 2)
    private BigDecimal orderTotalPrice;

    @Column(name = "Total_quantity")
    private Integer totalQuantity;

    @Column(name = "Order_status")
    private String orderStatus;

    @Column(name = "RAZORPAY_Order_id")
    private String razorpayOrderId;

    @Column(name = "RAZORPAY_payment_id")
    private String razorpayPaymentId;

    @Column(name = "DELIVERY_date")
    private LocalDate deliveryDate;

    @Column(name = "Delivery_status")
    private String deliveryStatus;

    @Column(name = "CREATED_AT")
    private Instant createdAt;

    @Column(name = "Updated_at")
    private Instant updatedAt;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "User_ID", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ADDR_ID", nullable = false)
    private ShippingAddress shippingAddress;

    @OneToMany(mappedBy = "order")
    private List<OrderItem> items = new ArrayList<>();
}
