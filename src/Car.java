public class Car implements  Vehicle{
    private  int day;
    private  String model;


    public int getDay() {
        return day;
    }

    public void setDay(int day) {
        this.day = day;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }


    public Car(int day, String model) {
        this.day = day;
        this.model = model;
    }

    @Override
    public double calculateRentalCost() {
        return getDay()*50;
    }

    @Override
    public void displayDetails() {
        System.out.println("Car Model: "+ this.model+"\n"+"Daily Rental Rate: 50"+"\n"+"" +
                "Rental Cost: "+ this.calculateRentalCost());
    }
}
