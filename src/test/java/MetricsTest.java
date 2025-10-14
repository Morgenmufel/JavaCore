import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import renatius.salesAndCustomerAnalysis.*;

import java.time.LocalDateTime;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("MetricsTest")
public class MetricsTest {

    private List<Order> orders;
    private Customer c1, c2, c3;

    @BeforeEach
    void setUp() {
        c1 = new Customer("C1", "Alice", "a@mail.com", LocalDateTime.now(), 25, "Paris");
        c2 = new Customer("C2", "Bob", "b@mail.com", LocalDateTime.now(), 30, "London");
        c3 = new Customer("C3", "Charlie", "c@mail.com", LocalDateTime.now(), 22, "Paris");

        orders = List.of(
                new Order("O1", LocalDateTime.now(), c1,
                        List.of(new OrderItem("Phone", 1, 500, Category.ELECTRONICS)),
                        OrderStatus.DELIVERED),
                new Order("O2", LocalDateTime.now(), c2,
                        List.of(new OrderItem("Book", 3, 20, Category.BOOKS)),
                        OrderStatus.DELIVERED),
                new Order("O3", LocalDateTime.now(), c3,
                        List.of(new OrderItem("Phone", 2, 500, Category.ELECTRONICS)),
                        OrderStatus.SHIPPED),
                new Order("O4", LocalDateTime.now(), c1,
                        List.of(new OrderItem("T-shirt", 2, 30, Category.CLOTHING)),
                        OrderStatus.DELIVERED),
                new Order("O4", LocalDateTime.now(), c1,
                        List.of(new OrderItem("T-shirt", 2, 30, Category.CLOTHING)),
                        OrderStatus.SHIPPED),
                new Order("O4", LocalDateTime.now(), c1,
                        List.of(new OrderItem("T-shirt", 2, 30, Category.CLOTHING)),
                        OrderStatus.NEW),
                new Order("O4", LocalDateTime.now(), c1,
                        List.of(new OrderItem("T-shirt", 2, 30, Category.CLOTHING)),
                        OrderStatus.PROCESSING),
                new Order("O4", LocalDateTime.now(), c1,
                        List.of(new OrderItem("T-shirt", 2, 30, Category.CLOTHING)),
                        OrderStatus.PROCESSING),
                new Order("O4", LocalDateTime.now(), c1,
                        List.of(new OrderItem("T-shirt", 2, 30, Category.CLOTHING)),
                        OrderStatus.SHIPPED)

        );
    }

    @Test
    void testUniqueCities() {
        List<String> cities = Metrics.uniqueCities(orders);
        assertEquals(Set.of("Paris", "London"), new HashSet<>(cities));
    }

    @Test
    void testTotalIncome() {
        int total = Metrics.totalIncome(orders);
        assertEquals(620, total);
    }

    @Test
    void testPopularItemBySales() {
        Map.Entry<String, Integer> popular = Metrics.popularItemBySales(orders);
        assertNotNull(popular);
        assertEquals("T-shirt", popular.getKey());
        assertEquals(12, popular.getValue());
    }

    @Test
    void testAverageIncome() {
        double avg = Metrics.averageIncome(orders);
        assertTrue(avg > 200 && avg < 210);
    }

    @Test
    void testRegularCustomers() {
        List<Order> manyOrders = new ArrayList<>(orders);
        for (int i = 0; i < 4; i++) {
            manyOrders.add(new Order("OX" + i, LocalDateTime.now(), c1,
                    List.of(new OrderItem("Book", 1, 10, Category.BOOKS)),
                    OrderStatus.DELIVERED));
        }

        List<Customer> result = Metrics.regularCustomers(manyOrders);
        assertEquals(1, result.size());
        assertEquals(c1, result.get(0));
    }

}
