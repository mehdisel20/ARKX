public class Car extends Vehicle {
    private int NumbersOfDoors;


    public Car(String make, String model, double rentalPrice, boolean isRented, int NumbersOfDoors) {
        super(make, model, rentalPrice, isRented);
        this.NumbersOfDoors = NumbersOfDoors;
    }

    @Override
    public void displayInfo(){
        System.out.println("[ Car]" + getMake() + " " + getModel() +
                " Numbers of doors: " + NumbersOfDoors +
                " Price per day: $" + getRentalPrice() +
                " Available: " + !isRented());
    }
}
