package org.example;
import java.util.Scanner;
public class SeriesModel {

    public String SeriesId;
    public String SeriesName;
    public String SeriesAge;
    public String SeriesNumberOfEpisodes;

    private String[][] seriesList;
    private int count;
    private Scanner scanner;

    public SeriesModel() {
        seriesList = new String[10][4]; // Start with capacity for 10 series
        count = 0;
        scanner = new Scanner(System.in);
    }

    public void launch() {
        System.out.println("\nLATEST SERIES - 2025");
        System.out.println("*************************************************");
        System.out.println("Enter (1) to launch menu or any other key to exit");

        String input = scanner.next();

        if (input.equals("1")) {
            menu();
        } else {
            System.exit(0);
        }
    }

    private void menu() {
        System.out.println("\n");
        System.out.println("Please select one of the following menu items: ");
        System.out.println("(1) Capture a new series.");
        System.out.println("(2) Search for a series.");
        System.out.println("(3) Update series age restriction.");
        System.out.println("(4) Delete a series.");
        System.out.println("(5) Print series report.");
        System.out.println("(6) Exit Application.");

        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                captureSeries();
                break;
            case 2:
                searchSeries();
                break;
            case 3:
                updateSeries();
                break;
            case 4:
                deleteSeries();
                break;
            case 5:
                printReport();
                break;
            case 6:
                System.exit(0);
                break;
            default:
                System.out.println("Invalid choice!");
        }

        // Return to menu after completing an operation
        menu();
    }

    void captureSeries() {
        if (count >= seriesList.length) {
            // Increase array size if needed
            String[][] newList = new String[seriesList.length + 10][4];
            for (int i = 0; i < seriesList.length; i++) {
                newList[i] = seriesList[i];
            }
            seriesList = newList;
        }

        System.out.println("CAPTURE A NEW SERIES");
        System.out.println("******************************************");

        System.out.print("Enter Series ID: ");
        SeriesId = scanner.next();

        scanner.nextLine();
        System.out.print("Enter Series Name: ");
        SeriesName = scanner.nextLine();

        System.out.print("Enter Series Age Restriction: ");
        SeriesAge = scanner.next();

        System.out.print("Number Of Episodes: ");
        SeriesNumberOfEpisodes = scanner.next();

        seriesList[count][0] = SeriesId;
        seriesList[count][1] = SeriesName;
        seriesList[count][2] = SeriesAge;
        seriesList[count][3] = SeriesNumberOfEpisodes;

        count++;
        System.out.println("Series processed successfully!!!");
    }

    void searchSeries() {
        System.out.print("Enter the series id to search: ");
        System.out.println("--------------------------------");
        SeriesId = scanner.next();

        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (seriesList[i][0].equals(SeriesId)) {
                printSeries(i);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Series not found!");
        }
    }

    void updateSeries() {
        System.out.print("Enter the series id to update: ");
        SeriesId = scanner.next();

        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (seriesList[i][0].equals(SeriesId)) {
                System.out.println("Updating series: " + seriesList[i][1]);

                // Validate age restriction
                boolean validAge = false;
                while (!validAge) {
                    System.out.print("Enter the series age restriction: ");
                    String newAge = scanner.next();

                    try {
                        int ageValue = Integer.parseInt(newAge);
                        if (ageValue >= 2 && ageValue <= 18) {
                            seriesList[i][2] = newAge;
                            validAge = true;
                            System.out.println("Series updated successfully!");
                        } else {
                            System.out.println("Error: Age must be between 2 and 18!");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Error: Please enter a valid number!");
                    }
                }

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Series not found!");
        }
    }

    void deleteSeries() {
        System.out.print("Enter the series id to delete: ");
        SeriesId = scanner.next();

        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (seriesList[i][0].equals(SeriesId)) {
                // Shift all elements after this one forward
                for (int j = i; j < count - 1; j++) {
                    seriesList[j] = seriesList[j + 1];
                }
                count--;
                System.out.println("Series deleted successfully!");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Series not found!");
        }
    }

    void printReport() {
        if (count == 0) {
            System.out.println("No series in the database!");
            return;
        }

        System.out.println("SERIES REPORT");
        System.out.println("******************************************");

        for (int i = 0; i < count; i++) {
            printSeries(i);
            System.out.println("-------------------------------------------");
        }
    }

    private void printSeries(int index) {
        System.out.println("Series " + (index + 1));
        System.out.println("SERIES ID: " + seriesList[index][0]);
        System.out.println("SERIES NAME: " + seriesList[index][1]);
        System.out.println("AGE RESTRICTION: " + seriesList[index][2]);
        System.out.println("NUMBER OF EPISODES: " + seriesList[index][3]);
    }
}
