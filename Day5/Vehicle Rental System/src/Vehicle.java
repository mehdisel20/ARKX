public class Vehicle {
    private String make;
    private String model;
    private double rentalPrice;
    private boolean isRented;

    public Vehicle(String make, String model, double rentalPrice, boolean isRented){
        this.make = make;
        this.model = model;
        this.rentalPrice = rentalPrice;
        this. isRented = isRented;
    }

    public String getMake(){
        return make;
    }

    public String getModel(){
        return model;
    }

    public double getRentalPrice(){
        return rentalPrice;
    }

    public boolean isRented(){
        return isRented;
    }

    public void setRented(boolean rented){
        isRented = rented;
    }

    public void displayInfo(){
        System.out.println("Make: " + make + ", Model" + model + ", Price per day: " + rentalPrice + ", Available: " + !isRented);
    }

}
