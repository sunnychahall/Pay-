package spring.payment.Merchant.Service.Impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import spring.payment.Common.Enums.MerchantStatus;
import spring.payment.Common.Enums.UserRole;
import spring.payment.Common.Exception.DuplicateResourceException;
import spring.payment.Merchant.Dto.Request.MerchantSignUpRequest;
import spring.payment.Merchant.Dto.Response.MerchantResponse;
import spring.payment.Merchant.Entity.AppUser;
import spring.payment.Merchant.Entity.Merchant;
import spring.payment.Merchant.Repository.AppUserRepository;
import spring.payment.Merchant.Repository.MerchantRepository;
import spring.payment.Merchant.Service.AuthService;



@Service
@RequiredArgsConstructor
@Slf4j
public class AuthServiceImpl implements AuthService {

    private final AppUserRepository appUserRepository;

    private final MerchantRepository merchantRepository;

    @Override
    @Transactional
    public MerchantResponse signup(MerchantSignUpRequest request) {
        if (merchantRepository.existsByEmail(request.email()))
        {
            throw new DuplicateResourceException("DUPLICATE_MERCHANT_EMAIL",
                    "Merchant with email already exists: " + request.email());
        }

        Merchant merchant = Merchant.builder()
                .businessName(request.businessName())
                .businessType(request.businessType())
                .name(request.name())
                .email(request.email())
                .merchantStatus(MerchantStatus.PENDING_KYC)
                .build();


        merchant = merchantRepository.save(merchant);

        AppUser appUser = AppUser.builder()
                .email(request.email())
                .merchant(merchant)
               .passwordHash(request.password())  //TO-DO Encrypt using Bcrypt
                .role(UserRole.OWNER)
                .build();

        appUserRepository.save(appUser);

        return new MerchantResponse(merchant.getId(), merchant.getName(),
                merchant.getEmail(),
                merchant.getBusinessName(), merchant.getBusinessType(),
                merchant.getMerchantStatus());
    }
}
