package DecoratorPattern;

import FactoryMethodPattern.Shipment;
/*
 * Concrete Decorator : บริการห่อของขวัญ
 */
public class GiftWrapDecorator extends ShipmentDecorator {

 public GiftWrapDecorator(Shipment wrappShipment) {
        super(wrappShipment);
    }

 @Override
    public String getlnfo() {
        return super.getlnfo()+"+ Gift Wrapped";
    }

    @Override
    public double getCost() {
        return super.getCost()+50.0;
    }
    
}
