public  abstract  class Passenger {

    protected String name;
    protected int id;
    protected Car reservedCar;
    protected double tripCost;


    public Passenger(String name, int id)
    {
        this.name=name;
        this.id=id;

    }

    public int getId() {
        return id;
    }

    public void setId(int id)
    {
        this.id=id;

    }
    public abstract void reservedCar (Car car);
    

    public  abstract void Display();


    public abstract void PrintWelcome();






}









