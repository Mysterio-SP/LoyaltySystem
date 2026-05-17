package org.example;

import java.math.BigDecimal;

public class UserDiscount {

    private TypeOfDiscount type;

    private BigDecimal discount;

    public UserDiscount(TypeOfDiscount type, BigDecimal discount) {
        this.type = type;
        this.discount = discount;
    }

    public TypeOfDiscount getType() {
        return type;
    }

    public void setType(TypeOfDiscount type) {
        this.type = type;
    }

    public BigDecimal getDiscount() {
        return discount;
    }

    public void setDiscount(BigDecimal discount) {
        this.discount = discount;
    }
}
