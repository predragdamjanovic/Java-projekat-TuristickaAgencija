package classes;

import enums.Vacations;

public class WinterVacation extends Vacation implements Comparable<Vacation> {
    private String equipmentOptions;

    public WinterVacation(String destination, double duration, double price, boolean available, Vacations typeOfVacation, String equipmentOptions) {
        super(destination, duration, price, available, typeOfVacation);
        this.equipmentOptions = equipmentOptions;
    }

    @Override
    public void vacationDetails() {
        System.out.println("Destination: " + getDestination() + ", Duration: " + getDuration() + ", Price: " + getPrice() + ", VacationType: " + getTypeOfVacation() + ", EquipmentOptions: " + getEquipmentOptions() + ", Available: " + isAvailable()+"\n");
    }

    @Override
    public void priceDetails() {
        System.out.println("Price of this vacation is: " + getPrice() + " €\n");
    }

    public String getEquipmentOptions() {
        return equipmentOptions;
    }

    public void setEquipmentOptions(String equipmentOptions) {
        this.equipmentOptions = equipmentOptions;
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
}
