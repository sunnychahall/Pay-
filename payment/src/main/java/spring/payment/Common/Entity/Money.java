package spring.payment.Common.Entity;


import jakarta.persistence.Embeddable;
import jdk.dynalink.beans.StaticClass;
import lombok.AllArgsConstructor;


@Embeddable
public class Money {
    private int amountUnits;
    private String currency;

    private Money(int amountUnits, String currency) {
        this.amountUnits = amountUnits;
        this.currency = currency;
    }


    public static Money of(int amountUnits, String currency) {
        return new Money(amountUnits, currency);
    }


    public static Money inr(int amountUnits) {
        return new Money(amountUnits, "INR");
    }

    public Money add(Money other) {
        if(!other.currency.equals(this.currency)) {
            throw new IllegalArgumentException("Currencies do not match");
        }
        return new Money(this.amountUnits + other.amountUnits, this.currency);
    }

    public Money subtract(Money other) {
        if(!other.currency.equals(this.currency)) {
            throw new IllegalArgumentException("Currencies do not match");
        }
        return new Money(this.amountUnits - other.amountUnits, this.currency);
    }
}
