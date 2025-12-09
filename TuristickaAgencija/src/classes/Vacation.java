package classes;

import enums.Vacations;

public abstract class Vacation {
    private String destination;
    private double duration;
    private double price;
    private boolean available;

    public Vacation(String destination, double duration, double price, boolean available, Vacations typeOfVacation) {
        this.destination = destination;
        this.duration = duration;
        this.price = price;
        this.available = available;
        this.typeOfVacation = typeOfVacation;
    }

    private Vacations typeOfVacation;

    public abstract void vacationDetails();

    public abstract void priceDetails();

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public double getDuration() {
        return duration;
    }

    public void setDuration(double duration) {
        this.duration = duration;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Vacations getTypeOfVacation() {
        return typeOfVacation;
    }

    public void setTypeOfVacation(Vacations typeOfVacation) {
        this.typeOfVacation = typeOfVacation;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}
