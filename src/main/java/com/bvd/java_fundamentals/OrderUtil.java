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

        if (lines == null || lines.isEmpty()) {
            return Collections.emptyList();
        }

        return lines.stream()
                .map(line -> line.split(","))
                .filter(parts -> parts.length == 7)
                .map(parts -> new Order(
                        parts[0].trim(),
                        parts[1].trim(),
                        LocalDate.parse(parts[2].trim()),
                        parts[3].trim(),
                        parts[4].trim(),
                        new BigDecimal(parts[5].trim()),
                        Integer.parseInt(parts[6].trim())
                ))
                .collect(Collectors.toList());

    }

    // calculate revenue by day
    // revenue = unitPrice * quantity
    public static Map<LocalDate, BigDecimal> revenueByDay(final List<Order> orders) {
        if (orders == null || orders.isEmpty()) {
            return Collections.emptyMap();
        }
        return orders.stream()
                .collect(Collectors.groupingBy(
                        Order::orderDate,
                        Collectors.mapping(
                                order -> order.getRevenue(order.unitPrice(), order.quantity()),
                                Collectors.reducing(BigDecimal.ZERO, BigDecimal::add))));
    }

    // get top "n" products by revenue
    public static List<Map.Entry<String, BigDecimal>> topProductsByRevenue(final List<Order> orders, final int n) {
        if (orders == null || orders.isEmpty() || n < 0 || n > orders.size()) {
            return Collections.emptyList();
        }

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
        if (orders == null || orders.isEmpty() || minCategories < 0) {
            return Collections.emptyList();
        }
        Map<String, Set<String>> customersWithCategoryDiversity = orders.stream()
                .collect(Collectors.groupingBy(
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
        if (orders == null || orders.isEmpty() || product == null || product.isEmpty()) {
            return Optional.empty();
        }

        return orders.stream()
                .filter(o -> o.productName() != null &&
                        o.productName().trim().toLowerCase().contains(product.toLowerCase()))
                .findFirst();
    }
}
