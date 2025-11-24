import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CustomerServiceTest {

    private CustomerService customerService;

    @BeforeEach
    void setUp() {
        customerService = new CustomerService();
    }

    @Test
    void registerCustomer_withAge18_shouldReturnTrue() {
        Customer customer = new Customer(1, "João", "joao@example.com", 18, true);
        assertTrue(customerService.registerCustomer(customer));
    }

    @Test
    void registerCustomer_withAge99_shouldReturnTrue() {
        Customer customer = new Customer(2, "Maria", "maria@example.com", 99, true);
        assertTrue(customerService.registerCustomer(customer));
    }

    @Test
    void registerCustomer_withAge17_shouldReturnFalse() {
        Customer customer = new Customer(3, "Pedro", "pedro@example.com", 17, true);
        assertFalse(customerService.registerCustomer(customer));
    }

    @Test
    void registerCustomer_withAge100_shouldReturnFalse() {
        Customer customer = new Customer(4, "Ana", "ana@example.com", 100, true);
        assertFalse(customerService.registerCustomer(customer));
    }

    @Test
    void registerCustomer_withValidAge_shouldReturnTrue() {
        Customer customer = new Customer(5, "Carlos", "carlos@example.com", 50, true);
        assertTrue(customerService.registerCustomer(customer));
    }

    @Test
    void updateCustomer_whenActive_shouldReturnTrue() {
        Customer customer = new Customer(6, "Lucas", "lucas@example.com", 30, true);
        boolean result = customerService.updateCustomer(customer, "Lucas Silva", "lucas.silva@example.com", 31);
        
        assertTrue(result);
        assertEquals("Lucas Silva", customer.getName());
        assertEquals("lucas.silva@example.com", customer.getEmail());
        assertEquals(31, customer.getAge());
    }

    @Test
    void updateCustomer_whenInactive_shouldReturnFalse() {
        Customer customer = new Customer(7, "Julia", "julia@example.com", 25, false);
        boolean result = customerService.updateCustomer(customer, "Julia Santos", "julia.santos@example.com", 26);
        
        assertFalse(result);
        assertEquals("Julia", customer.getName()); // Nome não deve mudar
    }

    @Test
    void deleteCustomer_whenActive_shouldReturnTrue() {
        Customer customer = new Customer(8, "Roberto", "roberto@example.com", 40, true);
        assertTrue(customerService.deleteCustomer(customer));
    }

    @Test
    void deleteCustomer_whenInactive_shouldReturnFalse() {
        Customer customer = new Customer(9, "Fernanda", "fernanda@example.com", 35, false);
        assertFalse(customerService.deleteCustomer(customer));
    }

    @Test
    void registerCustomer_withValidEmail_shouldReturnTrue() {
        Customer customer = new Customer(10, "Paulo", "paulo@example.com", 28, true);
        assertTrue(customerService.registerCustomer(customer));
    }

    @Test
    void registerCustomer_withEmailWithoutAt_shouldReturnFalse() {
        Customer customer = new Customer(11, "Sandra", "sandraexample.com", 30, true);
        assertFalse(customerService.registerCustomer(customer));
    }

    @Test
    void registerCustomer_withEmailWithoutDomain_shouldReturnFalse() {
        Customer customer = new Customer(12, "Ricardo", "ricardo@", 45, true);
        assertFalse(customerService.registerCustomer(customer));
    }

    @Test
    void registerCustomer_withAllValidFields_shouldReturnTrue() {
        Customer customer = new Customer(13, "Mariana Silva", "mariana.silva@example.com", 32, true);
        assertTrue(customerService.registerCustomer(customer));
    }
}