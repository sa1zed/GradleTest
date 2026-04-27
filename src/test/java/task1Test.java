
import org.example.Order;
import org.example.task1;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.BeforeEach;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class task1Test {
    private List<Order> orders;
    @BeforeEach
    void setUp() {
        orders = Arrays.asList(
                new Order(1L, "Ivan", 3000, true),
                new Order(2L, "Anna", 9000, true),
                new Order(3L, "Oleg", 7000, false),
                new Order(4L, "Maria", 12000, true),
                new Order(5L, "Kate", 5500, true)
        );
    }
    @Test
    @DisplayName("Первый")
    void testFilterAndSortOrders() {
        List<Long> result = task1.FilterOrder(orders);
        assertEquals(List.of(4L,2L,5L),result);
    }
    @Test
    @DisplayName("Второй")
    void testFilterAndSortOrders2() {
        List<Long> result = task1.FilterOrder(orders);
        assertEquals(List.of(4L,2L,5L),result);
    }
}
