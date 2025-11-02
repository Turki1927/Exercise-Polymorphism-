public class Truck implements  Vehicle{
    private String type;
    private  int week;


    public Truck(String type, int week) {
        this.type = type;
        this.week = week;
    }


    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getWeek() {
        return week;
    }

    public void setWeek(int week) {
        this.week = week;
    }


    @Override
    public void displayDetails() {
        System.out.println("Truk Type: "+ this.type+"\n"+"Daily Rental Rate: 500"+"\n"+"" +
                "Rental Cost: "+ this.calculateRentalCost());
    }


    @Override
    public double calculateRentalCost() {
        return getWeek()*500;
    }
}
