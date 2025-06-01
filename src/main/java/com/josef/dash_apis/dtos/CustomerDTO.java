package com.josef.dash_apis.dtos;

import com.josef.dash_apis.models.CustomerModel;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;


@Getter
@Setter
@NoArgsConstructor
public class CustomerDTO {

    @NotBlank(message = "Company name is required")
    private String companyName;
    @NotBlank(message = "Contact name is required")
    private String contactName;
    private String contactTitle;
    private String address;
    private String city;
    private String region;
    private String postalCode;
    private String country;
    private String phone;
    @Email(message = "Email is not valid")
    private String email;
    private LocalDateTime registrationDate;
    @PositiveOrZero(message = "Credit limit cannot be negative")
    private double creditLimit;
    @Schema(description = "Customer type", example = "BUSINESS")
    private CustomerModel.CustomerType customerType;

    public CustomerDTO(CustomerModel customerModel) {
        this.companyName = customerModel.getCompanyName();
        this.contactName = customerModel.getContactName();
        this.contactTitle = customerModel.getContactTitle();
        this.address = customerModel.getAddress();
        this.city = customerModel.getCity();
        this.region = customerModel.getRegion();
        this.postalCode = customerModel.getPostalCode();
        this.country = customerModel.getCountry();
        this.phone = customerModel.getPhone();
        this.email = customerModel.getEmail();
        this.registrationDate = customerModel.getRegistrationDate();
        this.creditLimit = customerModel.getCreditLimit();
        this.customerType = customerModel.getCustomerType();
    }


    public static CustomerDTO fromCustomerModel_toCustomerDTO(CustomerModel customerModel) {
        return new CustomerDTO(customerModel);
    }
}
