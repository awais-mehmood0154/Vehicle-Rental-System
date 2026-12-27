public class Car extends Vehicle {
    private int numberOfDoors;
    public Car(String vehicleId, String brand, String model,
               double pricePerDay, int numberOfDoors) {
        super(vehicleId, brand, model, pricePerDay);
        this.numberOfDoors = numberOfDoors;
    }
    public int getNumberOfDoors() {
        return numberOfDoors;
    }
    public void setNumberOfDoors(int numberOfDoors) {
        if (numberOfDoors > 0) {
            this.numberOfDoors = numberOfDoors;
        }
    }
    @Override
    public double calculateRentalCost(int days) {
        if (days > 0) {
            return getPricePerDay() * days;
        }
        return 0;
    }
    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Number of Doors: " + numberOfDoors);
    }
}