import classes.*;
import enums.Vacations;

import java.util.ArrayList;
import java.util.Scanner;

public class TravelAgencyDemo {
    public static void main(String[] args) {

        //Instanciranje objekata uporebom polimorfizma
        TravelAgency travelAgency = new TravelAgency();
        //Instanciranje objekata tipa SummerVacation
        Vacation summerVacation1 = new SummerVacation("Cancun", 30.0, 500, true, Vacations.SUMMER, "snorkeling");
        Vacation summerVacation2 = new SummerVacation("Hawaii", 32.0, 600, false, Vacations.SUMMER, "surfing");
        Vacation summerVacation3 = new SummerVacation("Maldives", 28.0, 700, true, Vacations.SUMMER, "scuba diving");
        //Instanciranje objekata tipa WinterVacation
        Vacation winteringVacation1 = new WinterVacation("Bolu", 23.5, 200, false, Vacations.WINTER, "None");
        Vacation winteringVacation2 = new WinterVacation("Aspen", 54.0, 500, true, Vacations.WINTER, "Skiing");
        Vacation winteringVacation3 = new WinterVacation("Hokkaido", 30.0, 345, true, Vacations.WINTER, "Snowboarding");

        //Dodavanje u listu
        travelAgency.addVacation(summerVacation1);
        travelAgency.addVacation(summerVacation2);
        travelAgency.addVacation(summerVacation3);
        travelAgency.addVacation(winteringVacation1);
        travelAgency.addVacation(winteringVacation2);
        travelAgency.addVacation(winteringVacation3);

        ArrayList<Vacation> vacationsList = travelAgency.getVacations();

        //Poredjenje objekata po ceni tipa SummerVacation
        int compare = ((SummerVacation) summerVacation1).compareTo(summerVacation2);
        if (compare == -1) {
            System.out.println("Price of first vacation is more expencive!\n");
        } else if (compare == 1) {
            System.out.println("Price of second vacation is more expencive!\n");
        } else {
            System.out.println("Prices are same!\n");
        }
        //Poredjeje objeka po ceni tipa WinterVacation
        int compare2 = ((WinterVacation) winteringVacation1).compareTo(summerVacation2);
        if (compare2 == -1) {
            System.out.println("Price of first vacation is more expencive!\n");
        } else if (compare2 == 1) {
            System.out.println("Price of second vacation is more expencive!\n");
        } else {
            System.out.println("Prices are same!\n");
        }

        //Primena abstraktnih metoda
        ((SummerVacation) summerVacation3).priceDetails();
        ((WinterVacation) winteringVacation3).priceDetails();
        ((SummerVacation) summerVacation3).vacationDetails();
        ((WinterVacation) winteringVacation3).vacationDetails();

        Scanner sc = new Scanner(System.in);

        //Upisivanje
        OutputFileManager outputFileManager = new OutputFileManager("vacation.txt");
        Thread outputThread = new Thread(outputFileManager);
        outputThread.start();

        //Citanje
        InputFileManager inputFileManager = new InputFileManager("vacation.txt");
        Thread inputThread = new Thread(inputFileManager);
        inputThread.start();

        // Čekanje da se završi čitanje iz liste
        synchronized (inputThread) {
            try {
                inputThread.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            boolean iterating = true;
            // Nakon što se nit završi, izvršavanje korisničkog izbora
            while (iterating == true) {
                System.out.println("");
                System.out.println("Pick an option:");
                System.out.println("1. See all destinations");
                System.out.println("2. Remove vacation");
                System.out.println("3. Sell vacation1");
                System.out.println("4. Available destinations");
                System.out.println("5. Unvalable destination with exception");
                System.out.println("6. Exit");
                int choice = sc.nextInt();
                switch (choice) {
                    case 1:
                        travelAgency.arrPrintDestinations(vacationsList);
                        break;
                    case 2:
                        travelAgency.removeVacation(winteringVacation1);
                        break;
                    case 3:
                        travelAgency.sellVacation(summerVacation1);
                        break;
                    case 4:
                        travelAgency.vacationAvailable(vacationsList);
                        break;
                    case 5:
                        travelAgency.checkingAvailability(winteringVacation1);
                        break;
                    case 6:
                        System.out.println("Exiting...");
                        iterating = false;
                        break;
                    default:
                        System.out.println("Invalid choice. Please pick again.");

                }
            }
        }
    }
}
