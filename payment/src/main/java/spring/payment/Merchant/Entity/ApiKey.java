package spring.payment.Merchant.Entity;

import jakarta.persistence.*;
import spring.payment.Common.Enums.Environment;

import java.time.LocalDateTime;
import java.util.UUID;


@Entity
@Table(name = "api_keys")
public class ApiKey {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;


    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "merchant_id", nullable = false)
    private Merchant merchant;


    @Column(nullable = false, length = 50)
    private String keyId;


    @Column(nullable = false, length = 200)
    private String keySecretHash;


    //private String webhook_secret_hash;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private Environment environment;


    @Column(nullable = false)
    private boolean enabled = true;

    private LocalDateTime lastUsedAt;

    private LocalDateTime createdAt;


    private LocalDateTime rotatedAt;

    private LocalDateTime gracePeriodExpiresAt;

}
