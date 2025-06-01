package com.josef.dash_apis.models;

import com.josef.dash_apis.dtos.CustomerDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "Customer")
@Getter
@Setter
@NoArgsConstructor
public class CustomerModel {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "customer_id")
    private Long customerId;

    @NotBlank(message = "Company name is required")
    @Column(name = "company_name")
    private String companyName;

    @NotBlank(message = "Contact name is required")
    @Column(name = "contact_name")
    private String contactName;

    @Column(name = "contact_title")
    private String contactTitle;

    @Column(name = "address")
    private String address;

    @Column(name = "city")
    private String city;

    @Column(name = "region")
    private String region;

    @Column(name = "postal_code")
    private String postalCode;

    @Column(name = "country")
    private String country;

    @Column(name = "phone")
    private String phone;

    @Column(name = "email")
    @Email(message = "Email is not valid")
    private String email;

    @Column(name = "registration_date")
    private LocalDateTime registrationDate;

    @Column(name = "credit_limit")
    @PositiveOrZero(message = "Credit limit cannot be negative")
    private double creditLimit;

    public enum CustomerType {
    INDIVIDUAL,
    BUSINESS
    };

    @Schema(description = "Customer type", example = "BUSINESS")
    @Enumerated(EnumType.STRING)
    @Column(name = "customer_type")
    private CustomerType customerType;

    public CustomerModel(CustomerDTO customerDTO) {
        this.companyName = customerDTO.getCompanyName();
        this.contactName = customerDTO.getContactName();
        this.contactTitle = customerDTO.getContactTitle();
        this.address = customerDTO.getAddress();
        this.city = customerDTO.getCity();
        this.region = customerDTO.getRegion();
        this.postalCode = customerDTO.getPostalCode();
        this.country = customerDTO.getCountry();
        this.phone = customerDTO.getPhone();
        this.email = customerDTO.getEmail();
        this.registrationDate = customerDTO.getRegistrationDate() != null
                                            ? customerDTO.getRegistrationDate()
                                            : LocalDateTime.now();
        this.creditLimit = customerDTO.getCreditLimit();
        this.customerType = customerDTO.getCustomerType();
    }

    public static CustomerModel fromCustomerDTO_toCustomerModel(CustomerDTO customerDTO) {
        return new CustomerModel(customerDTO);
    }
}
