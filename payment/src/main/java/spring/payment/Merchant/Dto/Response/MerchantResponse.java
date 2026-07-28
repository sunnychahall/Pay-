package spring.payment.Merchant.Dto.Response;

import spring.payment.Common.Enums.BusinessType;
import spring.payment.Common.Enums.MerchantStatus;

import java.util.UUID;

public record MerchantResponse(
        UUID Id,

        String name,

        String email,

        String businessName,

        BusinessType businessType,

        MerchantStatus merchantStatus

) {
}
