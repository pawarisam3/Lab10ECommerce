package FactoryMethodPattern;
/*
 * Concrete Product : การจัดส่งแบบมาตรฐาน
 */
public class StandardShipment implements Shipment{

    @Override
    public String getlnfo() {
        return("Standard Delivery");
    }

    @Override
    public double getCost() {
        return 50.0;
    }
    
}
