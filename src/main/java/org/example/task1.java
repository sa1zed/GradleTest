package org.example;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class task1 {
    public static void main(String[] args) {
        List<Order> orders = new ArrayList<>();
        orders.add(new Order(1L, "Ivan", 3000, true));
        orders.add(new Order(2L, "Anna", 9000, true));
        orders.add(new Order(3L, "Oleg", 7000, false));
        orders.add(new Order(4L, "Maria", 12000, true));
        orders.add(new Order(5L, "Kate", 5500, true));

        System.out.println(FilterOrder(orders));
    }

    public static List<Long> FilterOrder(List<Order> orders){
        return orders.stream()
                .filter(Order::isPaid)
                .filter(order -> order.getAmount() > 5000)
                .sorted(Comparator.comparingInt(Order::getAmount).reversed())
                .map(Order::getId)
                .collect(Collectors.toList());
    }
}
