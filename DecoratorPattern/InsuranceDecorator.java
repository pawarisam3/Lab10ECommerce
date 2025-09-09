package DecoratorPattern;
import DataModels.*;
import FactoryMethodPattern.Shipment;
/**
 * Concrete Decorator : บริการประกันสินค้า
 */
public class InsuranceDecorator extends ShipmentDecorator {
    private final Order order;
     public InsuranceDecorator(Shipment wrappShipment, Order order) {
        super(wrappShipment);
        this.order = order;
    }

     @Override
    public String getlnfo() {
        return super.getlnfo()+ "+ Insurance";
    }

    @Override
    public double getCost() {
        //ค่าประกัน 10% ของราคาสินค้า
        return super.getCost() + (order.getTotalPrice()*0.10) ;
    }
}

