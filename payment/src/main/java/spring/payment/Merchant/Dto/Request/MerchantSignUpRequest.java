package spring.payment.Merchant.Dto.Request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import spring.payment.Common.Enums.BusinessType;

public record MerchantSignUpRequest(

    @NotNull(message = "Name is required")
    @Size(max = 50, message = "Name can't be longer than 50 characters")
    String name,


    @NotNull(message = "Email is required")
    @Email(message = "Email should be valid")
    String email,


    @NotNull(message = "Password is required")
    @Size(min = 8, message = "Password must be at least 8 characters long")
    String password,


    @Size(max = 50, message = "Business name can't be longer than 50 characters")
    String  businessName,


    BusinessType businessType
) {
}
