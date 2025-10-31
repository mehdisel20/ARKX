public class Bike extends Vehicle{
    private boolean hasHelmet;


    public Bike(String make, String model, double rentalPrice, boolean isRented, boolean hasHelmet) {
        super(make, model, rentalPrice, isRented);
        this.hasHelmet = hasHelmet;
    }

    @Override
    public void displayInfo(){
        System.out.println("[Bike] " + getMake() + " " + getModel() +
        " Price per day: " + getRentalPrice() +
        " Available: " + !isRented());
    }
}
