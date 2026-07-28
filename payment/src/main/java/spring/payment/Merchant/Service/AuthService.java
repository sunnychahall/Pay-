package spring.payment.Merchant.Service;

import spring.payment.Merchant.Dto.Request.MerchantSignUpRequest;
import spring.payment.Merchant.Dto.Response.MerchantResponse;

public interface AuthService {
    MerchantResponse signup(MerchantSignUpRequest request);

}
