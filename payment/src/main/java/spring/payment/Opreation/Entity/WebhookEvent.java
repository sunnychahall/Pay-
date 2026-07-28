package spring.payment.Opreation.Entity;


import jakarta.persistence.*;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import spring.payment.Common.Enums.WebhookEventStatus;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

@Entity
@Table(name = "webhook_event")
public class WebhookEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;


    @Column(nullable = false)
    private UUID merchantId;



    @Column(nullable = false, length = 100)
    private String eventType;


    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private Map<String, Object> payload;


    @Column(nullable = false)
    private String targetUrl;


    @Column(nullable = false)
    private String signature;


    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private WebhookEventStatus status;


    @Column(nullable = false)
    private Integer attempts = 0;


    private LocalDateTime nextRetryAt;


    private LocalDateTime lastAttemptAt;


    private Integer lastRespondCode;


    @Column(length = 100)
    private String lastResponseBody;



    private LocalDateTime deliveredAt;

}
