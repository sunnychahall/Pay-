package spring.payment.Merchant.Entity;

import jakarta.persistence.*;

import java.util.UUID;





@Entity
@Table(name = "merchant_webhook_configs")
public class MerchantWebhookConfig {

        @Id
        @GeneratedValue(strategy = GenerationType.UUID)
        private UUID id;


        @ManyToOne(fetch = FetchType.LAZY, optional = false)
        @JoinColumn(name = "merchant_id", nullable = false)
        private Merchant merchant;


        @Column(nullable = false, length = 500)
        private String targetUrl;  //www.Zara.comm/webhook/sucess

        @Column(length = 255)
        private String webhookSecretHash;

        @Column(nullable = false)
        private boolean enabled = true;


        @Column(length = 255)
        private String eventTypes;
        //comma separated list of event


    }


