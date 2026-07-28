package spring.payment.Merchant.Entity;

import jakarta.persistence.*;
import lombok.*;
import spring.payment.Common.Enums.UserRole;

import java.util.UUID;


@Entity
@Table(name = "app_user")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AppUser {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "merchant_id")
    private Merchant merchant;


    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String passwordHash;



    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserRole role;

}
