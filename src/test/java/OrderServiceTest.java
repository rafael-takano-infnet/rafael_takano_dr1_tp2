import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private PaymentProcessor paymentProcessor;

    @InjectMocks
    private OrderService orderService;

    @Test
    void processOrder_whenPaymentApproved_shouldReturnTrue() {
        double amount = 100.0;
        when(paymentProcessor.processPayment(amount)).thenReturn(true);

        boolean result = orderService.processOrder(amount);

        assertTrue(result);
        verify(paymentProcessor).processPayment(amount);
    }

    @Test
    void processOrder_whenPaymentDeclined_shouldReturnFalse() {
        double amount = 50.0;
        when(paymentProcessor.processPayment(amount)).thenReturn(false);

        boolean result = orderService.processOrder(amount);

        assertFalse(result);
        verify(paymentProcessor).processPayment(amount);
    }
}