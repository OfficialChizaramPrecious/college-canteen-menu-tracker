import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int n = 0;

        // Ask for the number of canteen items
        while (true) {
            try {
                System.out.print("Enter the number of canteen items: ");
                n = Integer.parseInt(input.nextLine());

                if (n <= 0) {
                    System.out.println("Please enter a positive number.");
                    continue;
                }

                break;

            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter a whole number.");
            }
        }

        // Create an array to store Day 1 prices
        int[] dayOnePrices = new int[n];

        // Collect prices
        for (int i = 0; i < n; i++) {

            boolean entered = false;

            while (!entered) {
                try {
                    System.out.print("Enter price for item "
                            + (i + 1) + ": ");

                    int price = Integer.parseInt(input.nextLine());

                    dayOnePrices[i] = price;
                    entered = true;

                } catch (NumberFormatException e) {
                    System.out.println(
                            "Invalid price! Please enter an integer."
                    );

                } catch (ArrayIndexOutOfBoundsException e) {
                    System.out.println(
                            "Invalid array index. Please try again."
                    );

                } finally {
                    System.out.println("Input attempt finished.");
                }
            }
        }

        // Display the complete Day 1 price list
        System.out.println("\n===== DAY 1 PRICE LIST =====");

        for (int i = 0; i < dayOnePrices.length; i++) {
            System.out.println(
                    "Item " + (i + 1) + ": " + dayOnePrices[i]
            );
        }

// Calculate minimum, maximum and average prices

int minimum = dayOnePrices[0];
int maximum = dayOnePrices[0];
int total = 0;

for (int i = 0; i < dayOnePrices.length; i++) {

    if (dayOnePrices[i] < minimum) {
        minimum = dayOnePrices[i];
    }

    if (dayOnePrices[i] > maximum) {
        maximum = dayOnePrices[i];
    }

    total += dayOnePrices[i];
}

double average = (double) total / dayOnePrices.length;

System.out.println("\n===== DAY 1 STATISTICS =====");
System.out.println("Minimum price: " + minimum);
System.out.println("Maximum price: " + maximum);
System.out.println("Average price: " + average);

        // Create a 2D array for three days
        int[][] pricesByDay = new int[3][n];

        // Copy Day 1 prices into the first row
        for (int i = 0; i < n; i++) {
            pricesByDay[0][i] = dayOnePrices[i];
        }

        System.out.println("\n===== PRICES BY DAY =====");

        for (int day = 0; day < 3; day++) {
            System.out.print("Day " + (day + 1) + ": ");

            for (int item = 0; item < n; item++) {
                System.out.print(pricesByDay[day][item] + " ");
            }

            System.out.println();
        }

        // Update a price in the 2D array
        System.out.print("\nEnter day index (0-2): ");
        int dayIndex = Integer.parseInt(input.nextLine());

        System.out.print("Enter item index (0-" + (n - 1) + "): ");
        int itemIndex = Integer.parseInt(input.nextLine());

        try {
            if (dayIndex < 0 || dayIndex >= 3 ||
                itemIndex < 0 || itemIndex >= n) {

                throw new ArrayIndexOutOfBoundsException();
            }

            System.out.print("Enter the new price: ");
            int newPrice = Integer.parseInt(input.nextLine());

            pricesByDay[dayIndex][itemIndex] = newPrice;

            System.out.println("Price updated successfully!");

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid day or item index!");

        } catch (NumberFormatException e) {
            System.out.println("Please enter valid integer values.");
        }

        // Display updated table
        System.out.println("\n===== UPDATED PRICE TABLE =====");

        for (int day = 0; day < 3; day++) {
            System.out.print("Day " + (day + 1) + ": ");

            for (int item = 0; item < n; item++) {
                System.out.print(pricesByDay[day][item] + " ");
            }

            System.out.println();
        }

        // Copy Day 1 prices into a separate array
        int[] DayOne = new int[n];

        for (int i = 0; i < n; i++) {
            DayOne[i] = pricesByDay[0][i];
        }

        // Display the DayOne array
        System.out.println("\n===== DAY ONE ARRAY =====");

        for (int i = 0; i < DayOne.length; i++) {
            System.out.print(DayOne[i] + " ");
        }

        System.out.println();

        // LINEAR SEARCH

        System.out.print("\nEnter price to search for: ");
        int searchPrice = Integer.parseInt(input.nextLine());

        boolean found = false;

        System.out.println("\n===== LINEAR SEARCH RESULTS =====");

        for (int i = 0; i < DayOne.length; i++) {

            if (DayOne[i] == searchPrice) {
                System.out.println(
                    "Price found at index: " + i
                );

                found = true;
            }
        }

        if (!found) {
            System.out.println("Not found");
        }

        // BUBBLE SORT

        int swaps = 0;

        for (int i = 0; i < DayOne.length - 1; i++) {

            for (int j = 0; j < DayOne.length - 1 - i; j++) {

                if (DayOne[j] > DayOne[j + 1]) {

                    int temp = DayOne[j];

                    DayOne[j] = DayOne[j + 1];

                    DayOne[j + 1] = temp;

                    swaps++;
                }
            }
        }

        // Display sorted array
        System.out.println("\n===== BUBBLE SORT RESULTS =====");

        for (int i = 0; i < DayOne.length; i++) {
            System.out.print(DayOne[i] + " ");
        }

        System.out.println();

        System.out.println("Total swaps performed: " + swaps);

        input.close();
    }
}

