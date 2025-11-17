package com.bvd.java_fundamentals.model;

import java.math.BigDecimal;
import java.time.LocalDate;

//public class Order {
//    String orderId;
//    String customerId;
//    LocalDate orderDate;
//    String productName;
//    String category;
//
//}

public record Order(String orderId, String customerId, LocalDate orderDate,
                    String productName, String category, BigDecimal unitPrice, Integer quantity) {
    public BigDecimal getRevenue(BigDecimal unitPrice, Integer quantity) {
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }
}