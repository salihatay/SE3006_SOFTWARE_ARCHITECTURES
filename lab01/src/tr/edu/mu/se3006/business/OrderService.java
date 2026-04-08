package tr.edu.mu.se3006.business;
import tr.edu.mu.se3006.persistence.ProductRepository;

public class OrderService {
    private final ProductRepository productRepository;

    // Constructor Injection
    public OrderService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public void placeOrder(Long productId, int quantity) {
        // 1. Find product via repository
        var product = productRepository.findById(productId);
        if (product == null) {
            throw new IllegalArgumentException("Product not found");
        }
        // 2. Check stock
        if (product.getStock() < quantity) {
            throw new IllegalArgumentException("Insufficient stock");
        }
        // 3. Reduce stock
        product.setStock(product.getStock() - quantity);
        // 4. Save updated product
        productRepository.save(product);
    }
}
