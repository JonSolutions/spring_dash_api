package com.josef.dash_apis.models;

import com.josef.dash_apis.v1.v1dtos.v1OrderDTO;
import jakarta.persistence.*;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "Orders")
@Getter
@Setter
@NoArgsConstructor
public class OrderModel {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "order_id")
    private Long orderId;

    @Column(name = "customer_id")
    private Long customerId;

    @Column(name = "employee_id")
    private Long employeeId;

    @Column(name = "order_date")
    private LocalDateTime orderDate;

    @Column(name = "required_date")
    private LocalDateTime requiredDate;

    @Column(name = "shipped_date")
    private LocalDateTime shippedDate;

    @Column(name = "ship_via")
    private Long shipVia;

    @Column(name = "freight")
    @PositiveOrZero(message = "Freight cannot be negative")
    private double freight;

    @Column(name = "ship_name")
    private String shipName;

    @Column(name = "ship_address")
    private String shipAddress;

    @Column(name = "ship_city")
    private String shipCity;

    @Column(name = "ship_region")
    private String shipRegion;

    @Column(name = "ship_postal_code")
    private String shipPostalCode;

    @Column(name = "ship_country")
    private String shipCountry;

    @Column(name = "order_status")
    private String orderStatus;

    @Column(name = "total_amount")
    @PositiveOrZero(message = "Total amount cannot be negative")
    private double totalAmount;

    public OrderModel(v1OrderDTO v1OrderDTO){
        this.customerId = v1OrderDTO.getCustomerId();
        this.employeeId = v1OrderDTO.getEmployeeId();
        this.orderDate = v1OrderDTO.getOrderDate();
        this.requiredDate = v1OrderDTO.getRequiredDate();
        this.shippedDate = v1OrderDTO.getShippedDate();
        this.shipVia = v1OrderDTO.getShipVia();
        this.freight = v1OrderDTO.getFreight();
        this.shipName = v1OrderDTO.getShipName();
        this.shipAddress = v1OrderDTO.getShipAddress();
        this.shipCity = v1OrderDTO.getShipCity();
        this.shipRegion = v1OrderDTO.getShipRegion();
        this.shipPostalCode = v1OrderDTO.getShipPostalCode();
        this.shipCountry = v1OrderDTO.getShipCountry();
        this.orderStatus = v1OrderDTO.getOrderStatus();
        this.totalAmount = v1OrderDTO.getTotalAmount();
    }

    public static OrderModel fromOrderDTO_toOrderModel(v1OrderDTO v1OrderDTO) {
        return new OrderModel(v1OrderDTO);
    }
}
