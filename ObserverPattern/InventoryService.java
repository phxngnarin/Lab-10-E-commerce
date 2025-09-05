package ObserverPattern;
import DataModels.*;


public class InventoryService implements OrderObserver{

    public void update(Order order) {
        System.out.println("[Inventory Service] Stock has updated for order "  + order.orderId());
    }
    
}
