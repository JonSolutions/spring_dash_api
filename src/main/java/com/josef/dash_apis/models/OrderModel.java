package com.josef.dash_apis.models;

import com.josef.dash_apis.dtos.OrderDTO;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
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

    public OrderModel(OrderDTO orderDTO){
        this.customerId = orderDTO.getCustomerId();
        this.employeeId = orderDTO.getEmployeeId();
        this.orderDate = orderDTO.getOrderDate();
        this.requiredDate = orderDTO.getRequiredDate();
        this.shippedDate = orderDTO.getShippedDate();
        this.shipVia = orderDTO.getShipVia();
        this.freight = orderDTO.getFreight();
        this.shipName = orderDTO.getShipName();
        this.shipAddress = orderDTO.getShipAddress();
        this.shipCity = orderDTO.getShipCity();
        this.shipRegion = orderDTO.getShipRegion();
        this.shipPostalCode = orderDTO.getShipPostalCode();
        this.shipCountry = orderDTO.getShipCountry();
        this.orderStatus = orderDTO.getOrderStatus();
        this.totalAmount = orderDTO.getTotalAmount();
    }

    public static OrderModel fromOrderDTO_toOrderModel(OrderDTO orderDTO) {
        return new OrderModel(orderDTO);
    }
}
