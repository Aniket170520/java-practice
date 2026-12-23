package designpattern.structural.facade;

public class OrderFacade {
    private final InventoryService inventoryService = new InventoryService();
    private final PaymentService paymentService = new PaymentService();
    private final ShippingService shippingService = new ShippingService();

    public void placeOrder(){
        inventoryService.checkStock();
        paymentService.makePayment();
        shippingService.shipOrder();
    }

//    OrderFacade orderFacade = new OrderFacade();
//        orderFacade.placeOrder();
}
