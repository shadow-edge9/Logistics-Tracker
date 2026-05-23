package com.mi6.logistics;

public class StandardParcel extends Parcel implements Trackable {

    private String currentLocation;
    private int priority;

    StandardParcel(String trackingID, double weight, String location) throws InvalidWeightException
    {
        super(trackingID, weight);
        this.currentLocation = location;
    }


    @Override
    public double calculateShippingCost()
    {
        return weight*5;
    }

    @Override
    public void displayInfo()
    {
        System.out.println("TrackingID: "+getTrackingID());
        System.out.println("Shipping: STANDARD");
        getTrackingStatus();
        System.out.println("Weight: "+getWeight());
        double shippingCost = calculateShippingCost();
        System.out.println("Shipping Cost: "+shippingCost);
        System.out.println("\n");
    }

    @Override
    public String getTrackingStatus() {
        return "TRACKING STATUS: In Transit";
    }

    public String updateRoute(String city)
    {
        this.currentLocation = city;
        return "TRACKING ID: "+ this.getTrackingID()+ "\nRoute Updated to: "+city;
    }

    public String updateRoute(String city, int priorityLevel)
    {
        this.currentLocation = city;
        this.priority = priorityLevel;
        return "TRACKING ID: "+ this.getTrackingID()+ "\nHigh Priority reroute initiated for: "+city+" [Priority Level: "+priorityLevel+"]";

    }
}
