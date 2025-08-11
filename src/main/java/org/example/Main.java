package org.example;

import static org.example.DataBase.*;

public class Main {
    static CarService carService = new CarService();

    public Main() {
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("""
                    1. Create car
                    2. Update car
                    3. Show cars
                    4. Delete car
                    
                    0. Exit
                    """);
            switch (scannerInt.nextInt()) {
                case 1 -> carService.createCar();
                case 2 -> carService.updateCar();
                case 3 -> carService.showCars();
                case 4 -> carService.deleteCar();
                case 0 -> {
                    System.out.println("goodbye!");
                    return;
                }
                default -> System.out.println("Invalid input");
            }
        }
    }
}
