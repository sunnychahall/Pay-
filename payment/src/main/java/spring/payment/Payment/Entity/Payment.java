package spring.payment.Payment.Entity;


import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import spring.payment.Common.Entity.Money;
import spring.payment.Common.Enums.PaymentMethod;
import spring.payment.Common.Enums.PaymentStatus;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

@Entity
@Table(name = "payments")
public class Payment {



    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.UUID)
    private UUID id;


    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(nullable = false, name = "order_id")
    private OrderRecord order;


    @Column(nullable = false)
    private UUID merchantId;


    @Embedded
    private Money amount;


    @Column(nullable = false, length = 100)
    private String idempotencyKey;


    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private PaymentStatus status;




    @Column(nullable = false)
    private PaymentMethod method;


    @JdbcTypeCode(SqlTypes.JSON)
    @Column(nullable = false, columnDefinition = "jsonb")
    private Map<String, Object> methodDetails;


    @Column(length = 100)
    private String bankReference;




    @Column(length = 100)
    private String errorCode;



    @Column(length = 255)
    private String errorDescription;


    private LocalDateTime authorizedAt;


    private LocalDateTime capturedAt;


    private LocalDateTime failedAt;



    private LocalDateTime refundedAt;


}
