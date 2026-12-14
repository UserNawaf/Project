public class Route {
    private String StratPickUpAddress;
    private String DestinationAddress;
    private double TripPrice;


    public Route(String stratPickUpAddress,String destinationAddress,double TripPrice)
    {
        this.StratPickUpAddress=stratPickUpAddress;
        this.DestinationAddress=destinationAddress;
        this.TripPrice=TripPrice;
    }

    public String getStratPickUpAddress() {
        return StratPickUpAddress;
    }

    public void setStratPickUpAddress(String stratPickUpAddress) {
        StratPickUpAddress = stratPickUpAddress;
    }


    public String getDestinationAddress() {
        return DestinationAddress;
    }

    public void setDestinationAddress(String destinationAddress) {
        DestinationAddress = destinationAddress;
    }

    public double getTripPrice() {
        return TripPrice;
    }

    public void setTripPrice(double tripPrice) {
        TripPrice = tripPrice;
    }
}






