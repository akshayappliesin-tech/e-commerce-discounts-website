package org.assignment.assignment_aa.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;
import org.antlr.v4.runtime.misc.NotNull;
import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "orders")
@NoArgsConstructor
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "order_id", columnDefinition = "UUID")
    private UUID order_id;

    @JsonProperty("order_status")
    private String order_status;
    @JsonProperty("order_date")
    private LocalDate order_date;
    @JsonProperty("order_time")
    private LocalDateTime order_time;
    @JsonProperty("order_note")
    private String order_note;
    @JsonProperty("order_payment_method")
    private String order_payment_method;
    @JsonProperty("order_tracking_number")

    @UuidGenerator(style = UuidGenerator.Style.AUTO)
    private String order_tracking_number;
    @JsonProperty("order_total")
    private Double order_total;

    @OneToMany(mappedBy = "orders", cascade = CascadeType.MERGE, orphanRemoval = true)
    @JsonProperty("listOfProducts")
    @NonNull
    private List<Product> listOfProducts = new ArrayList<>();

    // @ManyToOne defines the relationship to the Customer.
    // @JoinColumn specifies the actual foreign key column name in the 'orders' table.
    @ManyToOne
    @JoinColumn(name = "customer_email", nullable = false)
    @JsonProperty("customer")
    @NonNull
    private Customer customer;
}
