package spring.payment.Merchant.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import spring.payment.Merchant.Entity.AppUser;

import java.util.UUID;

public interface AppUserRepository extends JpaRepository<AppUser, UUID> {
}
