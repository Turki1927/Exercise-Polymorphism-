
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("Vehicle Rental System");

        List <Vehicle> rentedVehicle = new ArrayList<>();
        int userChoice=0;
Scanner sc = new Scanner( System.in);
try {
    while (userChoice != 5) {

        System.out.println("1.Rant a Car");
        System.out.println("2.Rent a Bike");
        System.out.println("3.Rent a Truck ");
        System.out.println("4.View Rented Vehicle");
        System.out.println("5.Exit");
        userChoice = sc.nextInt();
        sc.nextLine();
        switch (userChoice) {

            case 1:
                System.out.println("Enter Car Model");
                String carModel = sc.nextLine();
                System.out.println("Enter Rental Day");
                int rentalDayCar = sc.nextInt();
                Vehicle car = new Car(rentalDayCar, carModel);
                rentedVehicle.add(car);
                car.displayDetails();
                break;
            case 2:
                System.out.println("Enter Bike Brand");
                String bikeBrand = sc.nextLine();
                System.out.println("Enter Rental hours");
                int rentalHour = sc.nextInt();
                Vehicle bike = new Bike(bikeBrand, rentalHour);
                rentedVehicle.add(bike);
                bike.displayDetails();
                break;
            case 3:
                System.out.println("Enter Truck Type");
                String truckType = sc.nextLine();
                System.out.println("Enter Rental weeks");
                int rentalWeek = sc.nextInt();
                Vehicle truck = new Truck(truckType, rentalWeek);
                rentedVehicle.add(truck);
                truck.displayDetails();
                break;
            case 4:
                for (Vehicle v : rentedVehicle)
                    v.displayDetails();
                System.out.println("\n"+"*****************");

                break;
            case 5:
                System.out.println("Thank you for using the Vehicle Rental System ");
                System.exit(0);
                break;
            default:
                System.out.println("invalid option!");

        }


    }

}catch (InputMismatchException e){
    System.out.println("Enter numbers only (1-5)");
}



    }
}