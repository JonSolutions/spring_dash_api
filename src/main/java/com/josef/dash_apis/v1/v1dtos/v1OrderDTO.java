package com.josef.dash_apis.v1.v1dtos;

import com.josef.dash_apis.models.OrderModel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor
public class v1OrderDTO {
    private Long customerId;
    private Long employeeId;
    private LocalDateTime orderDate;
    private LocalDateTime requiredDate;
    private LocalDateTime shippedDate;
    private Long shipVia;
    private double freight;
    private String shipName;
    private String shipAddress;
    private String shipCity;
    private String shipRegion;
    private String shipPostalCode;
    private String shipCountry;
    private String orderStatus;
    private double totalAmount;

    public v1OrderDTO(OrderModel orderModel) {
        this.customerId = orderModel.getCustomerId();
        this.employeeId = orderModel.getEmployeeId();
        this.orderDate = orderModel.getOrderDate();
        this.requiredDate = orderModel.getRequiredDate();
        this.shippedDate = orderModel.getShippedDate();
        this.shipVia = orderModel.getShipVia();
        this.freight = orderModel.getFreight();
        this.shipName = orderModel.getShipName();
        this.shipAddress = orderModel.getShipAddress();
        this.shipCity = orderModel.getShipCity();
        this.shipRegion = orderModel.getShipRegion();
        this.shipPostalCode = orderModel.getShipPostalCode();
        this.shipCountry = orderModel.getShipCountry();
        this.orderStatus = orderModel.getOrderStatus();
        this.totalAmount = orderModel.getTotalAmount();
    }

    public static v1OrderDTO fromOrderModel_toOrderDTO(OrderModel orderModel) {
        return new v1OrderDTO(orderModel);
    }
}
