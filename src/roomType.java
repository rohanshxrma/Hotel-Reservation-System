public enum roomType
{
    STANDARD(2000.0),
    DELUXE(3500.0), 
    SUITE(6000.0);

    private final double pricePerNight;
    roomType(double pricePerNight)
    {
        this.pricePerNight = pricePerNight;
    }
    public double getPricePerNight()
    {
        return pricePerNight;
    }
    

}
