package renatius.salesAndCustomerAnalysis;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


public class TestStreamAPI {
    public static void main(String[] args) {

        List<Order> orders = List.of(
                new Order("ORD-1001", LocalDateTime.of(2025, 10, 1, 14, 35),
                        new Customer("CUST-001", "Alice Johnson", "alice.j@example.com",
                                LocalDateTime.of(2023, 5, 10, 9, 20), 29, "New York"),
                        List.of(
                                new OrderItem("iPhone 15 Pro", 1, 1299.99, Category.ELECTRONICS),
                                new OrderItem("Wireless Charger", 2, 49.99, Category.ELECTRONICS)
                        ),
                        OrderStatus.DELIVERED
                ),
                new Order("ORD-1002", LocalDateTime.of(2025, 10, 3, 10, 15),
                        new Customer("CUST-002", "Bob Smith", "bob.smith@example.com",
                                LocalDateTime.of(2024, 2, 21, 15, 45), 34, "New York"),
                        List.of(
                                new OrderItem("T-shirt 'Java Rocks'", 3, 19.99, Category.CLOTHING),
                                new OrderItem("Jeans Slim Fit", 1, 59.99, Category.CLOTHING)
                        ),
                        OrderStatus.SHIPPED
                ),
                new Order("ORD-1003", LocalDateTime.of(2025, 9, 29, 18, 40),
                        new Customer("CUST-003", "Carol Davis", "carol.davis@example.com",
                                LocalDateTime.of(2022, 12, 11, 11, 5), 42, "Chicago"),
                        List.of(
                                new OrderItem("Cookbook: Modern Cuisine", 2, 35.50, Category.BOOKS),
                                new OrderItem("Air Fryer", 1, 89.99, Category.HOME)
                        ),
                        OrderStatus.PROCESSING
                ),
                new Order("ORD-1003", LocalDateTime.of(2025, 9, 29, 18, 40),
                        new Customer("CUST-003", "Carol Davis", "carol.davis@example.com",
                                LocalDateTime.of(2022, 12, 11, 11, 5), 42, "Chicago"),
                        List.of(
                                new OrderItem("Cookbook: Modern Cuisine", 2, 35.50, Category.BOOKS),
                                new OrderItem("Air Fryer", 1, 89.99, Category.HOME)
                        ),
                        OrderStatus.PROCESSING
                ),
                new Order("ORD-1003", LocalDateTime.of(2025, 9, 29, 18, 40),
                        new Customer("CUST-003", "Carol Davis", "carol.davis@example.com",
                                LocalDateTime.of(2022, 12, 11, 11, 5), 42, "Chicago"),
                        List.of(
                                new OrderItem("Cookbook: Modern Cuisine", 2, 35.50, Category.BOOKS),
                                new OrderItem("Air Fryer", 1, 89.99, Category.HOME)
                        ),
                        OrderStatus.PROCESSING
                ),
                new Order("ORD-1003", LocalDateTime.of(2025, 9, 29, 18, 40),
                        new Customer("CUST-003", "Carol Davis", "carol.davis@example.com",
                                LocalDateTime.of(2022, 12, 11, 11, 5), 42, "Chicago"),
                        List.of(
                                new OrderItem("Cookbook: Modern Cuisine", 2, 35.50, Category.BOOKS),
                                new OrderItem("Air Fryer", 1, 89.99, Category.HOME)
                        ),
                        OrderStatus.PROCESSING
                ),
                new Order("ORD-1003", LocalDateTime.of(2025, 9, 29, 18, 40),
                        new Customer("CUST-003", "Carol Davis", "carol.davis@example.com",
                                LocalDateTime.of(2022, 12, 11, 11, 5), 42, "Chicago"),
                        List.of(
                                new OrderItem("Cookbook: Modern Cuisine", 2, 35.50, Category.BOOKS),
                                new OrderItem("Air Fryer", 1, 89.99, Category.HOME)
                        ),
                        OrderStatus.PROCESSING
                ),
                new Order("ORD-1003", LocalDateTime.of(2025, 9, 29, 18, 40),
                        new Customer("CUST-003", "Carol Davis", "carol.davis@example.com",
                                LocalDateTime.of(2022, 12, 11, 11, 5), 42, "Chicago"),
                        List.of(
                                new OrderItem("Cookbook: Modern Cuisine", 2, 35.50, Category.BOOKS),
                                new OrderItem("Air Fryer", 1, 89.99, Category.HOME)
                        ),
                        OrderStatus.PROCESSING
                ),
                new Order("ORD-1003", LocalDateTime.of(2025, 9, 29, 18, 40),
                        new Customer("CUST-003", "Carol Davis", "carol.davis@example.com",
                                LocalDateTime.of(2022, 12, 11, 11, 5), 42, "Chicago"),
                        List.of(
                                new OrderItem("Cookbook: Modern Cuisine", 2, 35.50, Category.BOOKS),
                                new OrderItem("Air Fryer", 1, 89.99, Category.HOME)
                        ),
                        OrderStatus.PROCESSING
                ),
                new Order("ORD-1004", LocalDateTime.of(2025, 10, 5, 16, 22),
                        new Customer("CUST-004", "David Lee", "david.lee@example.com",
                                LocalDateTime.of(2023, 3, 3, 8, 10), 25, "Chicago"),
                        List.of(
                                new OrderItem("LEGO Star Wars Set", 1, 149.99, Category.TOYS),
                                new OrderItem("Toy Car - Hot Wheels", 5, 5.99, Category.TOYS)
                        ),
                        OrderStatus.NEW
                ),
                new Order("ORD-1005", LocalDateTime.of(2025, 9, 25, 12, 45),
                        new Customer("CUST-005", "Emily Carter", "emily.c@example.com",
                                LocalDateTime.of(2021, 7, 15, 13, 30), 37, "Chicago"),
                        List.of(
                                new OrderItem("Perfume Chanel No.5", 1, 159.99, Category.BEAUTY),
                                new OrderItem("Makeup Brush Set", 1, 39.99, Category.BEAUTY)
                        ),
                        OrderStatus.CANCELLED
                ),
                new Order("ORD-1006", LocalDateTime.of(2025, 10, 6, 9, 12),
                        new Customer("CUST-006", "Frank Martin", "frank.m@example.com",
                                LocalDateTime.of(2024, 6, 8, 10, 5), 31, "Chicago"),
                        List.of(
                                new OrderItem("Smartwatch Galaxy Watch 6", 1, 299.99, Category.ELECTRONICS)
                        ),
                        OrderStatus.NEW
                ),
                new Order("ORD-1007", LocalDateTime.of(2025, 9, 30, 20, 5),
                        new Customer("CUST-007", "Grace Kim", "grace.k@example.com",
                                LocalDateTime.of(2023, 8, 12, 9, 0), 27, "Dallas"),
                        List.of(
                                new OrderItem("Yoga Mat", 1, 24.99, Category.HOME),
                                new OrderItem("Resistance Bands Set", 1, 19.99, Category.HOME)
                        ),
                        OrderStatus.SHIPPED
                ),
                new Order("ORD-1008", LocalDateTime.of(2025, 10, 7, 11, 45),
                        new Customer("CUST-008", "Henry Walker", "henry.w@example.com",
                                LocalDateTime.of(2022, 11, 9, 8, 45), 45, "Miami"),
                        List.of(
                                new OrderItem("Wireless Headphones", 1, 179.99, Category.ELECTRONICS),
                                new OrderItem("Laptop Stand", 1, 49.99, Category.HOME)
                        ),
                        OrderStatus.PROCESSING
                ),
                new Order("ORD-1009", LocalDateTime.of(2025, 9, 26, 15, 30),
                        new Customer("CUST-009", "Irene Scott", "irene.s@example.com",
                                LocalDateTime.of(2024, 1, 5, 13, 15), 39, "Denver"),
                        List.of(
                                new OrderItem("Skincare Set", 1, 99.99, Category.BEAUTY)
                        ),
                        OrderStatus.DELIVERED
                ),
                new Order("ORD-1010", LocalDateTime.of(2025, 10, 2, 8, 0),
                        new Customer("CUST-010", "Jack White", "jack.w@example.com",
                                LocalDateTime.of(2023, 9, 22, 17, 20), 33, "Austin"),
                        List.of(
                                new OrderItem("Bluetooth Speaker", 2, 79.99, Category.ELECTRONICS)
                        ),
                        OrderStatus.CANCELLED
                ),
                new Order("ORD-1011", LocalDateTime.of(2025, 10, 1, 19, 10),
                        new Customer("CUST-011", "Kate Miller", "kate.m@example.com",
                                LocalDateTime.of(2024, 5, 12, 10, 10), 26, "Atlanta"),
                        List.of(
                                new OrderItem("Novel: Atomic Habits", 1, 22.50, Category.BOOKS),
                                new OrderItem("Planner Notebook", 1, 12.99, Category.HOME)
                        ),
                        OrderStatus.DELIVERED
                ),
                new Order("ORD-1012", LocalDateTime.of(2025, 9, 27, 13, 55),
                        new Customer("CUST-012", "Liam Brown", "liam.b@example.com",
                                LocalDateTime.of(2022, 10, 15, 14, 25), 30, "San Diego"),
                        List.of(
                                new OrderItem("Men’s Jacket", 1, 89.99, Category.CLOTHING),
                                new OrderItem("Sneakers", 1, 109.99, Category.CLOTHING)
                        ),
                        OrderStatus.SHIPPED
                ),
                new Order("ORD-1013", LocalDateTime.of(2025, 10, 4, 17, 40),
                        new Customer("CUST-013", "Mia Lopez", "mia.l@example.com",
                                LocalDateTime.of(2023, 4, 6, 9, 50), 24, "Portland"),
                        List.of(
                                new OrderItem("Cookware Set", 1, 129.99, Category.HOME)
                        ),
                        OrderStatus.PROCESSING
                ),
                new Order("ORD-1014", LocalDateTime.of(2025, 10, 6, 20, 20),
                        new Customer("CUST-014", "Noah Davis", "noah.d@example.com",
                                LocalDateTime.of(2024, 7, 2, 11, 45), 35, "Las Vegas"),
                        List.of(
                                new OrderItem("Gaming Mouse", 1, 59.99, Category.ELECTRONICS),
                                new OrderItem("Mechanical Keyboard", 1, 119.99, Category.ELECTRONICS)
                        ),
                        OrderStatus.NEW
                ),
                new Order("ORD-1015", LocalDateTime.of(2025, 9, 28, 9, 10),
                        new Customer("CUST-015", "Olivia Harris", "olivia.h@example.com",
                                LocalDateTime.of(2021, 3, 14, 12, 0), 41, "Phoenix"),
                        List.of(
                                new OrderItem("Face Cream", 2, 34.99, Category.BEAUTY),
                                new OrderItem("Shampoo", 1, 19.99, Category.BEAUTY)
                        ),
                        OrderStatus.DELIVERED
                ),
                new Order("ORD-1016", LocalDateTime.of(2025, 10, 3, 7, 45),
                        new Customer("CUST-016", "Paul Green", "paul.g@example.com",
                                LocalDateTime.of(2023, 1, 25, 16, 35), 32, "Houston"),
                        List.of(
                                new OrderItem("Board Game: Catan", 1, 49.99, Category.TOYS)
                        ),
                        OrderStatus.NEW
                ),
                new Order("ORD-1017", LocalDateTime.of(2025, 10, 4, 11, 5),
                        new Customer("CUST-017", "Quinn Turner", "quinn.t@example.com",
                                LocalDateTime.of(2022, 8, 19, 10, 15), 28, "San Jose"),
                        List.of(
                                new OrderItem("Laptop Dell XPS 13", 1, 1399.99, Category.ELECTRONICS)
                        ),
                        OrderStatus.PROCESSING
                ),
                new Order("ORD-1018", LocalDateTime.of(2025, 10, 7, 15, 30),
                        new Customer("CUST-018", "Rachel Adams", "rachel.a@example.com",
                                LocalDateTime.of(2024, 9, 8, 14, 5), 36, "Philadelphia"),
                        List.of(
                                new OrderItem("Hair Dryer", 1, 59.99, Category.BEAUTY)
                        ),
                        OrderStatus.SHIPPED
                ),
                new Order("ORD-1019", LocalDateTime.of(2025, 9, 30, 13, 15),
                        new Customer("CUST-019", "Sam Wilson", "sam.w@example.com",
                                LocalDateTime.of(2023, 6, 1, 11, 0), 38, "San Antonio"),
                        List.of(
                                new OrderItem("Smart TV 55''", 1, 699.99, Category.ELECTRONICS),
                                new OrderItem("Wall Mount", 1, 49.99, Category.HOME)
                        ),
                        OrderStatus.DELIVERED
                ),
                new Order("ORD-1020", LocalDateTime.of(2025, 10, 8, 9, 50),
                        new Customer("CUST-020", "Tommy Young", "tommy.y@example.com",
                                LocalDateTime.of(2024, 11, 2, 9, 0), 23, "New Orleans"),
                        List.of(
                                new OrderItem("Backpack", 1, 59.99, Category.CLOTHING),
                                new OrderItem("Notebook", 2, 14.99, Category.BOOKS)
                        ),
                        OrderStatus.NEW
                )
        );
        Metrics.regularCustomers(orders);
    }
}
