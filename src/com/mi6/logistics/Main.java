package com.mi6.logistics;

abstract class Parcel implements Trackable
{
    private String trackingID;
    double weight;

    Parcel(String trackingID, double weight) throws InvalidWeightException
    {
        if(weight<=0)
        {
            throw new InvalidWeightException("INCONCEIVABLE WEIGHT VALUE DETECTED: "+weight, trackingID);
        }
        this.trackingID = trackingID;
        this.weight = weight;
    }
    Parcel()
    {
        this.trackingID="Not Assigned";
        this.weight = 0.00;
    }
    public abstract double calculateShippingCost();
    public abstract void displayInfo();

    public String getTrackingID() {
        return trackingID;
    }

    public double getWeight() {
        return weight;
    }
}
public class Main {
    public static void main(String[] args)
    {
        Parcel[] logisticMI6 = new Parcel[4];

        try{
            logisticMI6[0] = new ExpressParcel("MI6-A1", 10.5);
            logisticMI6[1] = new StandardParcel("CIA-SL6", 9.0, "London");
            logisticMI6[3] = new StandardParcel("AIB-9", 4.0, "Geneva");
            logisticMI6[2] = new ExpressParcel("MI-6 FAIL", -5.0);


        } catch (InvalidWeightException e){
            System.err.println("REJECTED ORDER ID: "+ e.getErrorID());
            System.err.println("[ERROR] "+ e.getMessage());
        } catch (Exception e) {
            System.err.println("GENERAL SYSTEM FAILURE");
        } finally {
            System.out.println("[SYSTEM] All Package Details Notified.");
        }

        System.out.println("= = = = = = M I 6   T R A C K E R   H U B = = = = = =\n");
        for(Parcel p: logisticMI6){
            if(p!= null)
            {
                p.displayInfo();
                if(p instanceof StandardParcel)
                { StandardParcel sp = (StandardParcel) p;

                    if (sp.getTrackingID().equals("AIB-9")) {
                        System.out.println(sp.updateRoute("Paris"));
                        System.out.println(sp.updateRoute("Berlin", 9));
                    }
                }
            }

        }

    }
}
