package org.example;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class DiscountService {

    UserDiscountService userDiscountService;

    DiscountService (UserDiscountService userDiscountService) {
        this.userDiscountService = userDiscountService;
    }

    public Cart applyDiscount(Long userId, Cart cart) {

        Optional<UserDiscount> discountOpt  = userDiscountService.getUserDiscount(userId);


        if (discountOpt.isEmpty()) {
            return cart;
        }

        UserDiscount discount = discountOpt.get();
        List<BuyItem> items = cart.getItems();

        if (items.isEmpty()) {
            return cart;
        }

        BigDecimal totalAmount = BigDecimal.ZERO;
        for (BuyItem item : items) {
            totalAmount = totalAmount.add(item.getPrice());
        }

        if (totalAmount.compareTo(BigDecimal.ZERO) <= 0) {
            return cart;
        }

        BigDecimal totalDiscount;

        // получаем скидку в зависимости от типа
        if (discount.getType() == TypeOfDiscount.PERCENT) {
            totalDiscount = totalAmount
                    .multiply(discount.getDiscount())
                    .divide(new BigDecimal("100"), 2, BigDecimal.ROUND_HALF_UP);
        } else {
            totalDiscount = discount.getDiscount();
            if (totalDiscount.compareTo(totalAmount) > 0) {
                totalDiscount = totalAmount;
            }
        }

        // распределяем скидку по товарам
        for (BuyItem item : items) {
            BigDecimal itemProportion = item.getPrice()
                    .divide(totalAmount, 10, BigDecimal.ROUND_HALF_UP);
            BigDecimal itemDiscount = totalDiscount
                    .multiply(itemProportion)
                    .setScale(2, BigDecimal.ROUND_HALF_UP);

            BigDecimal discountedPrice = item.getPrice().subtract(itemDiscount);
            item.setPriceWithDiscount(discountedPrice);
        }

        return cart;
    }
}
