package classes;

import exceptions.OutOfStockException;
import interfaces.TravelAgencyInterface;

import java.util.ArrayList;

public class TravelAgency implements TravelAgencyInterface {
    ArrayList<Vacation> vacations = new ArrayList<>();

    public ArrayList<Vacation> getVacations() {
        return vacations;
    }

    @Override
    public void addVacation(Vacation vacation) {
        System.out.println("Vacation is added successfuly!\n");
        vacations.add(vacation);
    }

    @Override
    public void removeVacation(Vacation vacation) {
        System.out.println("Vacation is removed successfuly!\n");
        vacations.remove(vacation);
    }

    @Override
    public void sellVacation(Vacation vacation) {
        if (vacation.isAvailable() == false) {
            throw new OutOfStockException("Sorry we could not sell this Vacation, it's not available!");
        } else {
            System.out.println("Vacation is sold successfuly!");
        }
    }

    @Override
    public void checkingAvailability(Vacation vacation) {
        if (vacation.isAvailable() ==false){
            throw new OutOfStockException("This vacation is not available!");
        }
    }

    public void vacationAvailable(ArrayList<Vacation> vacations) {
        for (Vacation vacation : vacations)
        if (vacation.isAvailable() != false) {
            System.out.println("\nVacation (destination): "+vacation.getDestination()+" available!");
        }
    }

    public static void arrPrintDestinations(ArrayList<Vacation> list) {
        int i = 1;
        for (Vacation vacation : list) {
            System.out.println(i + ". " + vacation.getDestination());
            i++;
        }
    }
}
