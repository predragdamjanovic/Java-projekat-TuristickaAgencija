package interfaces;

import classes.Vacation;

public interface TravelAgencyInterface {
    void addVacation(Vacation vacation);

    void removeVacation(Vacation vacation);

    void sellVacation(Vacation vacation);

    void checkingAvailability(Vacation vacation);



}
