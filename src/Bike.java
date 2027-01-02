public class Bike extends Vehicle {
    private int engineCC;
    public Bike(String vehicleId, String brand, String model,
                double pricePerDay, int engineCC) {
        super(vehicleId, brand, model, pricePerDay);
        this.engineCC = engineCC;
    }
    public int getEngineCC() {
        return engineCC;
    }
    public void setEngineCC(int engineCC) {
        if (engineCC > 0) {
            this.engineCC = engineCC;
        }
    }
    @Override
    public double calculateRentalCost(int days) {
        if (days > 0) {
            return getPricePerDay() * days;
        }
        return 0;
    }
}
