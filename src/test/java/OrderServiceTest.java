import org.example.Order;
import org.example.OrderRepository;
import org.example.OrderService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class OrderServiceTest {

    private OrderRepository orderRepository;
    private OrderService orderService;

    @BeforeEach
    void setUp() {
        orderRepository = Mockito.mock(OrderRepository.class);
        orderService = new OrderService(orderRepository);
    }

    @Test
    void testCalculateTotal_Success() {
        int orderId = 1;
        Order order = new Order("Book", orderId, 3, 100.0); // 3 * 100.0 = 300.0
        when(orderRepository.getOrderById(orderId)).thenReturn(Optional.of(order));
        double total = orderService.calculateTotal(orderId);
        assertEquals(300.0, total);
        verify(orderRepository, times(1)).getOrderById(orderId);
    }

    @Test
    void testCalculateTotal_OrderNotFound() {
        int orderId = 2;
        when(orderRepository.getOrderById(orderId)).thenReturn(Optional.empty());
        double total = orderService.calculateTotal(orderId);
        assertEquals(0.0, total);
        verify(orderRepository, times(1)).getOrderById(orderId);
    }

    @Test
    void testCalculateTotal_ZeroQuantityOrPrice() {
        int orderId = 3;
        Order order = new Order("Pen", orderId, 0, 50.0);
        when(orderRepository.getOrderById(orderId)).thenReturn(Optional.of(order));
        double total = orderService.calculateTotal(orderId);
        assertEquals(0.0, total);
        verify(orderRepository, times(1)).getOrderById(orderId);
    }
}
