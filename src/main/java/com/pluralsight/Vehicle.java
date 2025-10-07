package com.pluralsight;

public class Vehicle {
    // data members (fields)
    private long vehicleId;
    private String makeModel;
    private String color;
    private int odometerReading;
    private float price;

    // constructor (runs when you make a new Vehicle)
    public Vehicle(long vehicleId, String makeModel, String color, int odometerReading, float price) {
        this.vehicleId = vehicleId;
        this.makeModel = makeModel;
        this.color = color;
        this.odometerReading = odometerReading;
        this.price = price;
    }

    // getters (read the fields)
    public long getVehicleId() { return vehicleId; }
    public String getMakeModel() { return makeModel; }
    public String getColor() { return color; }
    public int getOdometerReading() { return odometerReading; }
    public float getPrice() { return price; }

    // setters (change the fields)
    public void setVehicleId(long vehicleId) { this.vehicleId = vehicleId; }
    public void setMakeModel(String makeModel) { this.makeModel = makeModel; }
    public void setColor(String color) { this.color = color; }
    public void setOdometerReading(int odometerReading) { this.odometerReading = odometerReading; }
    public void setPrice(float price) { this.price = price; }

    // helper to print a vehicle on one line
    public String toLine() {
        return vehicleId + " | " + makeModel + " | " + color + " | " + odometerReading + " miles | $" + price;
    }
}
