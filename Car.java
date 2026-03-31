public class Car {
    int noOfWheel;
    String color;
    float maxSpeed;
    float currentFuelInLitres;
    int noOfSeats;

    public void start() {
        if (currentFuelInLitres == 0) {
            System.out.println("Car is out of fuel, cannot start");
        } else if (currentFuelInLitres < 5) {
            System.out.println("Car is in reserved mode, please refuel");
        } else {
            System.out.println("Car is started....bruhhh...");
        }
    }

    public void drive() {
        currentFuelInLitres--;
        System.out.println("Car is driving");
    }

    public float getCurrentFuel() {
        return currentFuelInLitres;
    }

    public void addFuel(float fuel) {
        currentFuelInLitres += fuel;
    }
}
