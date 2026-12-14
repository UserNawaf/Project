public class Car {

    private String code;
    private Route route;
    private int MaxCapacity;

    public  Car(String code,Route route, int MaxCapacity)
    {
        this.code=code;
        this.route=route;
        this.MaxCapacity=MaxCapacity;
    }


    public String getCode()
    {
        return code;

    }


    public void setCode(String code)
    {
        this.code=code;

    }

    public  Route getRoute()
    {
        return route;
    }

    public void Route(Route route)
    {
        this.route=route;
    }


    public int getMaxCapacity()
    {
        return MaxCapacity;
    }

    public void setMaxCapacity(int maxCapacity) {
        MaxCapacity = maxCapacity;
    }


}
