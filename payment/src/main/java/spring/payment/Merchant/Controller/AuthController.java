package spring.payment.Merchant.Controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import spring.payment.Merchant.Dto.Request.MerchantSignUpRequest;
import spring.payment.Merchant.Dto.Response.MerchantResponse;
import spring.payment.Merchant.Repository.MerchantRepository;
import spring.payment.Merchant.Service.AuthService;

@RestController
@RequestMapping(path = "/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping(path = "/signup")
    public ResponseEntity<MerchantResponse> signUp(@RequestBody @Valid MerchantSignUpRequest request)
    {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                authService.signup(request)
        );
    }
}
