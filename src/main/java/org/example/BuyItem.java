package org.example;

import java.math.BigDecimal;

public class BuyItem {

    private final long productId;

    private final BigDecimal price;

    private BigDecimal finalPrice;

    BuyItem(Long productId, BigDecimal price) {

        this.productId = productId;
        this.price = price;
    }

    public long getProductId() {
        return productId;
    }

    public BigDecimal getPrice() {
        return this.price;
    }

    public BigDecimal getPriceWithDiscount() {
        return finalPrice;
    }

    public void setPriceWithDiscount(BigDecimal discountedPrice) {
        this.finalPrice = discountedPrice;
    }
}
