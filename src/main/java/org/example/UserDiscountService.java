package org.example;

import java.math.BigDecimal;
import java.util.Optional;

interface UserDiscountService {
    Optional<UserDiscount> getUserDiscount(Long userId);
}
