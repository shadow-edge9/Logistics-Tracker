package com.mi6.logistics;

public class ExpressParcel extends Parcel implements Trackable {


    ExpressParcel(String trackingID, double weight) throws InvalidWeightException
    {
        super(trackingID, weight);
    }

    @Override
    public double calculateShippingCost()
    {
        return (weight*10)+20;
    }

    @Override
    public void displayInfo()
    {
        System.out.println("TrackingID: "+getTrackingID());
        System.out.println("Shipping: EXPRESS");
        getTrackingStatus();
        System.out.println("Weight: "+getWeight());
        double shippingCost = calculateShippingCost();
        System.out.println("Shipping Cost: "+shippingCost);
        System.out.println("\n");

    }

    @Override
    public String getTrackingStatus() {
        return "TRACKING STATUS: Priority Overnight - Dispatched";
    }
}
