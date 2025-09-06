package FactoryMethodPattern;
/*
 * Concrete Product : การจัดส่งแบบด่วน
 */
public class ExpressShipment implements Shipment {

    @Override
    public String getlnfo() {
       return("Express Delivery");
    }

    @Override
    public double getCost() {
       return 150.0;
    }
    
}
