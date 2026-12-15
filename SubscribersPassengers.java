public class SubscribersPassengers extends Passenger
{

    public SubscribersPassengers(String name, int id)
    {
        super(name,id);
    }

    @Override
    public void reservedCar(Car car) {

        {
            if (car.getMaxCapacity() > 0)
            {

                reservedCar = car;
                car.setMaxCapacity(car.getMaxCapacity() - 1);

                double price = car.getRoute().getTripPrice();
                tripCost = price - (price * 0.50);

            }
            else

            {

     throw new IllegalStateException("Car is full");

            }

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
    public void PrintWelcome()
    {
        System.out.println("=============================");
        System.out.println("    Subscribers Passengers   ");
        System.out.println("==============================");

    }


}


