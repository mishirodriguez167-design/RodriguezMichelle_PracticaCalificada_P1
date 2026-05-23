import adapter.ExternalPayPalService;
import adapter.PayPalAdapter;
import model.Cart;
import model.Product;
import observer.AdminNotificationObserver;
import observer.EmailNotificationObserver;
import observer.InventoryObserver;
import service.OrderService;
import strategy.PercentageDiscountStrategy;

public class Main {

    public static void main(String[] args) {

        // 1. Crear productos

        Product laptop = new Product("Laptop", 3100);
        Product mouse = new Product("Mouse", 145);
        Product auriculares = new Product("Auriculares", 95);


        // 2. Agregar productos al carrito

        Cart cart = new Cart();

        cart.addProduct(laptop);
        cart.addProduct(mouse);
        cart.addProduct(auriculares);

        // Crear servicio de órdenes
        OrderService orderService = new OrderService();


        // 3. Aplicar estrategia de descuento (PATRÓN STRATEGY)

        orderService.setDiscountStrategy(
                new PercentageDiscountStrategy(10)
        );


        // 4. Procesar pago usando Adapter (PATRÓN ADAPTER)

        orderService.setPaymentProcessor(
                new PayPalAdapter(new ExternalPayPalService())
        );


        // 6. Notificar observadores (PATRÓN OBSERVER)
        orderService.addObserver(new EmailNotificationObserver());
        orderService.addObserver(new InventoryObserver());
        orderService.addObserver(new AdminNotificationObserver());


        // 5. Confirmar orden
        orderService.checkout(cart);
    }
}
