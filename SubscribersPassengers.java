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

                // non.
            {

             System.out.println("ّim sorry, car is full");

            }

        }
    }

    @Override
    public void Display()
    {
        System.out.println("Name : " + name);
        System.out.println("ID : "+ id);
        System.out.println("Price :"+tripCost);

    }

    @Override
    public void PrintWelcome()
    {
        System.out.println("=============================");
        System.out.println("    Subscribers Passengers   ");
        System.out.println("==============================");

    }


}


