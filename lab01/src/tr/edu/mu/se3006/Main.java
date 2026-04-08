package tr.edu.mu.se3006;
import tr.edu.mu.se3006.presentation.OrderController;
import tr.edu.mu.se3006.business.OrderService;
import tr.edu.mu.se3006.persistence.ProductRepository;

public class Main {
    public static void main(String[] args) {
        System.out.println("\uD83D\uDE80 System Starting...\n");

        // 1. Create the lowest layer (ProductRepository)
        var productRepository = new ProductRepository();

        // 2. Create the middle layer (OrderService) and inject the repository
        var orderService = new OrderService(productRepository);

        // 3. Create the top layer (OrderController) and inject the service
        var controller = new OrderController(orderService);

        System.out.println("--- Test Scenarios ---");
        // 4. Call handleUserRequest via the controller to test the system
        controller.handleUserRequest(1L, 2); // Success
        controller.handleUserRequest(2L, 25); // Insufficient stock
        controller.handleUserRequest(99L, 1); // Product not found
    }
}
