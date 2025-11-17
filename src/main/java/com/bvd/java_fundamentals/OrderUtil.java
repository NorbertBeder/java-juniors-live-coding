package com.bvd.java_fundamentals;

import com.bvd.java_fundamentals.model.Order;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/*
 * Implement the methods below so that the requirements are met.
 */
public class OrderUtil {

    private OrderUtil() {
    }

    // retrieve orders from csv lines
    public static List<Order> parseCsvLines(final List<String> lines) {
        // Write your code here and replace the return statement
        List<Order> orders = new ArrayList<>();
        String[] orderLines;

        for (String line : lines) {
            orderLines = line.split(",");
            try {
                String orderId = orderLines[0];
                String customerId = orderLines[1];
                LocalDate date = LocalDate.parse(orderLines[2]);
                String productName = orderLines[3];
                String category = orderLines[4];
                BigDecimal price = new BigDecimal(orderLines[5]);
                Integer quantity = Integer.parseInt(orderLines[6]);
                Order order = new Order(orderId, customerId, date, productName, category, price, quantity);
                orders.add(order);
            } catch (Exception ignored) {
            }
        }
        return orders;
    }

    // calculate revenue by day
    // revenue = unitPrice * quantity
    public static Map<LocalDate, BigDecimal> revenueByDay(final List<Order> orders) {
        return orders.stream()
                .collect(Collectors.groupingBy(Order::orderDate,
                        Collectors.mapping(order -> order.getRevenue(order.unitPrice(), order.quantity()),
                                Collectors.reducing(BigDecimal.ZERO, BigDecimal::add))));
    }

    // get top "n" products by revenue
    public static List<Map.Entry<String, BigDecimal>> topProductsByRevenue(final List<Order> orders, final int n) {
        Map<String, BigDecimal> productsByRevenue = orders.stream()
                .collect(Collectors.groupingBy(
                        Order::productName,
                        Collectors.mapping(
                                order -> order.unitPrice().multiply(BigDecimal.valueOf(order.quantity())),
                                Collectors.reducing(BigDecimal.ZERO, BigDecimal::add)
                        )
                ));

        return productsByRevenue.entrySet().stream()
                .sorted(Map.Entry.comparingByValue(
                        Comparator.reverseOrder()))
                .limit(n)
                .collect(Collectors.toList());
    }

    // get customers who ordered products from at least "minCategories" different categories
    public static List<String> customersWithCategoryDiversity(final List<Order> orders, final int minCategories) {
        Map<String, Set<String>> customersWithCategoryDiversity = orders.stream().collect(Collectors.groupingBy(
                Order::customerId,
                Collectors.mapping(Order::category, Collectors.toSet())
        ));

        return customersWithCategoryDiversity.entrySet().stream()
                .filter(entry -> entry.getValue().size() >= minCategories)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }


    // find the first product containing a given substring (case-insensitive)
    public static Optional<Order> findFirstProductContaining(final List<Order> orders, final String product) {
        // Write your code here and replace the return statement
        return Optional.empty();
    }
}
