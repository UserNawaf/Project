//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Route r = new Route("Riyadh", "Jeddah", 490);
        Route r2 = new Route("Jeddah", "Riyadh", 450);

        Car c = new Car("PC-01", r, 7);
        Car c2 = new Car("PC-02", r2, 0);


        Passenger[] passengers = new Passenger[5];


        passengers[0] = new SubscribersPassengers("Nawaf", 1222222);



        passengers[1] = new NonSubscribersPassengers("Naif", 1222223, true);



        try {

            passengers[0].reservedCar(c);
            passengers[1].reservedCar(c2);
        }
        catch (Exception e)
        {
            System.out.println(e.getMessage());
        }


        passengers[0].PrintWelcome();
        passengers[0].Display();
        passengers[1].PrintWelcome();
        passengers[1].Display();

    }

}