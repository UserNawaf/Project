public class NonSubscribersPassengers  extends Passenger
{
    private boolean discountCoupon;
    public NonSubscribersPassengers(String name,int id, boolean discountCoupon)
    {
        super(name,id);
        this.discountCoupon=discountCoupon;
    }

    public void reservedCar(Car car) {

        if (car.getMaxCapacity() > 0)
        {

            reservedCar = car;
            car.setMaxCapacity(car.getMaxCapacity() - 1);
            double price = car.getRoute().getTripPrice();

            if (discountCoupon == true)
            {
                tripCost = price - (price * 0.10);
            }
            else
            {
                tripCost = price;
            }

        }
        else
        {
    throw new IllegalStateException("Car is full");


        }
    }

    // 

public void Display()
{
    System.out.println("Name : " + name);
    System.out.println("ID : " + id);

    if (reservedCar != null)
    {
        System.out.println("Car : " + reservedCar.getCode());
        System.out.println("Price : " + tripCost);
    }
    else
    {
        System.out.println("No reservation");
    }
}

    @Override
    public void PrintWelcome() {

        System.out.println("=============================");
        System.out.println(" Non Subscribers Passengers ");
        System.out.println("==============================");
    }


}

