class Car {
    String model;
    double price;
    static int totalCars = 0;

    Car(String model, double price) {
        this.model = model;
        this.price = price;
        totalCars++;
    }

    static void displayTotalCars() {
        System.out.println("Total number of cars in inventory: " + totalCars);
    }
}

public class CarShowroomInventory {
    public static void main(String[] args) {
        new Car("Toyota Camry", 24000);
        new Car("Honda Accord", 26000);
        Car.displayTotalCars();
    }
}
