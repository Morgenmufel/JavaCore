package renatius.salesAndCustomerAnalysis;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Metrics {

    public static List<String> uniqueCities(List<Order> orders){
        List<String> ordersNew = orders.stream()
                .map(Order::getCustomer)
                .map(Customer::getCity)
                .distinct()
                .collect(Collectors.toList());
        return ordersNew;
    }

    public static int totalIncome(List<Order> orders){
        double totalIncome = orders.stream()
                .filter(s -> s.getStatus().equals(OrderStatus.DELIVERED))
                .flatMap(s -> s.getItems().stream())
                .mapToDouble(s -> s.getPrice() * s.getQuantity())
                .sum();
        return (int) totalIncome;
    }

    public static Map.Entry popularItemBySales(List<Order> orders){

        Map.Entry<String, Integer> pupularItem =  orders.stream()
                .flatMap(s -> s.getItems().stream())
                .collect(Collectors.groupingBy(
                        OrderItem::getProductName, Collectors.summingInt(OrderItem::getQuantity)
                ))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .orElse(null);

        if (pupularItem != null) System.out.println(pupularItem.getKey());
        return pupularItem;
    }

    public static double averageIncome(List<Order> orders){
        var resAVG =  orders.stream()
                .filter(order -> order.getStatus().equals(OrderStatus.DELIVERED))
                .flatMap(order -> order.getItems().stream())
                .mapToDouble(s -> s.getPrice() * s.getQuantity())
                .average()
                .getAsDouble();
        System.out.println(resAVG);
        return resAVG;
    }

    public static List<Customer> regularCustomers(List<Order> orders){

        List<Customer> regularCustomers = orders.stream()
                .collect(Collectors.groupingBy(Order::getCustomer, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(e -> e.getValue() >= 5)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());

        regularCustomers.forEach(System.out::println);

        return regularCustomers;
    }
}
