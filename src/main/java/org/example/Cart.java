package org.example;

import java.math.BigDecimal;
import java.util.List;

public class Cart {

    private List<BuyItem> buyItems;

    public Cart (List<BuyItem> buyItems) {
        this.buyItems = buyItems;
    }

    public List<BuyItem> getItems() {
        return buyItems;
    }

    public BigDecimal calculateTotalAmount() {
        BigDecimal total = BigDecimal.ZERO;
        for (BuyItem item : buyItems) {
            total = total.add(item.getPrice());
        }
        return total;
    }
}
