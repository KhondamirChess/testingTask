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
        Order order = new Order(orderId,"Book",  3, 100.0); // 3 * 100.0 = 300.0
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
        Order order = new Order(orderId, "Pen", 0, 50.0);
        when(orderRepository.getOrderById(orderId)).thenReturn(Optional.of(order));
        double total = orderService.calculateTotal(orderId);
        assertEquals(0.0, total);
        verify(orderRepository, times(1)).getOrderById(orderId);
    }

    @Test
    void testProcessOrder_Success() {
        Order order = new Order(1, "Laptop", 2,1500.00);
        when(orderRepository.saveOrder(order)).thenReturn(1);

        String result = orderService.processOrder(order);
        assertEquals("Order processed successfully", result);
        verify(orderRepository, times(1)).saveOrder(order);
    }

    @Test void testProcessOrder_Failure() {
        Order order = new Order(1, "Laptop", 2,1500.00);
        when(orderRepository.saveOrder(order)).thenReturn(0);

        String result = orderService.processOrder(order);
        assertEquals("Order processed failed", result);
        verify(orderRepository, times(1)).saveOrder(order);
    }
}
