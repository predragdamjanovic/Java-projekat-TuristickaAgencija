package classes;

import enums.Vacations;

public class SummerVacation extends Vacation implements Comparable<Vacation> {

    private String activities;

    public SummerVacation(String destination, double duration, double price, boolean available, Vacations typeOfVacation, String activities) {
        super(destination, duration, price, available, typeOfVacation);
        this.activities = activities;
    }

    @Override
    public void vacationDetails() {
        System.out.println("Destination: " + getDestination() + ", Duration: " + getDuration() + ", Price: " + getPrice() + ", VacationType: " + getTypeOfVacation() + ", Activities: " + getActivities()+" , Available: "+isAvailable()+"\n");
    }

    @Override
    public void priceDetails() {
        System.out.println("Price of this vacation is: "+getPrice()+" €\n");
    }

    @Override
    public int compareTo(Vacation anotherVacation) {
        if (getPrice() > anotherVacation.getPrice()) {
            return -1;
        } else if (getPrice() < anotherVacation.getPrice()) {
            return 1;
        } else {
            return 0;
        }
    }

    public String getActivities() {
        return activities;
    }

    public void setActivities(String activities) {
        this.activities = activities;
    }
}
