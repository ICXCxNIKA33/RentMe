
package JavaProjectPackage;
import java.util.Scanner;

public class RentMeManagementSystem {

    public static void main(String[] args) {

        // declare variables
        int menuChoice = 0;
        boolean Continue = true;
        Scanner input = new Scanner(System.in);

        // set up four arrays as directed by assignment instructions

        String[] owner = new String[10];
        /* An array of characters which will contain the last name of the owner. */

        int[][] availibleUnits = new int[10][3];
        /* An array of integers which will contain the number of bedrooms, bathrooms
         * and the availability status of the unit. */

        String[][] renter = new String[10][2];
        /* An array of characters which will contain the last names of the renter
         * and the name of the owner if the unit is rented,
         * or blank (empty string) if it is not. */

        int[][] renterRequest = new int[10][3];
        /* An array working in parallel with the renter array,
         * that will contain the number of bedrooms and bathrooms for which the renter is seeking
         * as well as a field to indicate if the renter is seeking a unit or wanting to be released.
         *
         * 0 - No request
         * 1 - Requesting a unit
         * 2 - Requesting release
         */

        do {

            // print introduction
            System.out.println("Welcome to Rent-Me's real-estate management program!");
            System.out.println("This program will help the user get started on Buying and selling");
            System.out.println("homes and/or real-estate.");
            System.out.println("Lets get started by asking for the type of user.\n");

            // display menu
            System.out.println("1. Real-estate owner: Buys and sells homes for profits.\n");
            System.out.println("2. Renter: Pays the Real-estate owner to live in their homes.\n");
            System.out.println("3. Rent-Me Mgmt Co. Rep: Employees who represent");
            System.out.println("company to expand the buissness\n");
            System.out.println("4: Quit.\n");
            System.out.println("5: Debug population.\n");
            System.out.println("Select your choice: \n");

            menuChoice = input.nextInt();

            switch (menuChoice) {

            case 1: // owner

                int makeAvailible;
                boolean availible;
                String ownName;

                System.out.println("Thank you for choosing Real-estate owner.");
                System.out.println("The owner is able to add and remove available housing data.");

                do {
                    System.out.println("Enter your last name: ");
                    ownName = input.next();

                    ownName = ownName.toUpperCase();

                    if (ownName.isEmpty()) {
                        System.out.println("Please fill out a name!");
                    }

                } while (ownName.isEmpty());

                do {

                    System.out.println("Please input the number of availible units for rent");
                    makeAvailible = input.nextInt();

                    availible = FormulateRents(owner, makeAvailible);

                } while (availible == false);

                // fill out entries in tables based on makeAvailible variable
                PopulateRooms(availibleUnits, owner, ownName, makeAvailible, input);

                break;

            case 2: // renter

                String renterName;
                int renterChoice;

                System.out.println("Thank you for choosing Renter.");
                System.out.println("The renter is able to search for "
                        + "and request housing based on availability.");

                do {

                    System.out.println("Enter your name: ");
                    renterName = input.next();

                    renterName = renterName.toUpperCase();

                    if (renterName.isEmpty()) {
                        System.out.println("Please fill out a name!");
                    }

                } while (renterName.isEmpty());

                System.out.println("Enter your option. You can: "
                        + "\n\n1) Request a unit for rent"
                        + "\n2) request to be released from a unit");

                renterChoice = input.nextInt();

                switch (renterChoice) {

                case 1:

                    RentRequest(renter, renterRequest, renterName, input);
                    break;

                case 2:

                    RentRelease(renterRequest, renter, renterName, input);
                    break;

                default:

                    System.out.println("Please choose the options 1 or 2.");
                }

                break;

            case 3: // representative

                int repChoice;

                System.out.println("Thank you for choosing Rent-Me Mgmt Co. Rep.");
                System.out.println("The management company Rep is able to assign available housing to renters, "
                        + "and to release renters from leases. They can check the number of units available for rent.");

                System.out.println("Enter your option. You can:"
                        + "\n\n1) search for rooms based on last name"
                        + "\n2) search for a room based on number of bedrooms and bathrooms."
                        + "\n3) Fill new room requests."
                        + "\n4) Release requested rooms.");

                repChoice = input.nextInt();

                switch (repChoice) {

                case 1:

                    SearchName(owner, availibleUnits, input);
                    break;

                case 2:

                    SearchBedBath(availibleUnits, owner, input);
                    break;

                case 3:

                    FillRequests(renter, owner, renterRequest, availibleUnits);
                    break;

                case 4:

                    FillReleases(renter, renterRequest, availibleUnits);
                    break;

                default:

                    System.out.println("Please choose the options 1, 2, 3, or 4.");
                }

                break;

            case 4: // quit

                System.out.println("Goodbye!");
                Continue = false;
                break;

            case 5: // debug

                DebugPopulate(availibleUnits, owner);
                System.out.println("Debug data populated!");
                break;

            default:

                System.out.println("Please choose the options 1, 2, 3, 4, or 5.");
            }

            if (menuChoice != 4) {

                System.out.println("Continue? y/n");

                char YN = input.next().charAt(0);

                if (YN == 'y' || YN == 'Y') {
                    Continue = true;
                }
                else {
                    Continue = false;
                }
            }

        } while (menuChoice != 4 && Continue == true);

        input.close();
    }


    public static boolean FormulateRents(String[] roomCatalouge, int toMakeAvailible) {

        // checks available rooms to get ready to populate

        int vacant = 0;

        for (String rooms : roomCatalouge) {

            if (rooms == null) {
                vacant++;
            }
        }

        if (toMakeAvailible <= 0) {
            System.out.println("Please enter at least one unit.");
            return false;
        }

        if (toMakeAvailible > vacant) {

            System.out.println("Amount of rooms requested exceeds availible rooms!"
                    + "\nCurrent number of availible rooms is : " + vacant
                    + "\nTotal number of rooms to be rented by RentMe is : 10.");

            return false;
        }
        else {
            return true;
        }
    }


    public static void PopulateRooms(int[][] availibleUnits, String[] owner,
            String name, int makeAvailible, Scanner input) {

        int bedrooms;
        int bathrooms;
        int populated = 0;

        // find empty slots and populate rooms

        for (int i = 0; i < owner.length && populated < makeAvailible; i++) {

            if (owner[i] == null) {

                owner[i] = name;

                System.out.println("Enter number of bedrooms for room: " + (i + 1) + ".");
                bedrooms = input.nextInt();

                availibleUnits[i][0] = bedrooms;

                System.out.println("Enter number of bathrooms for room: " + (i + 1) + ".");
                bathrooms = input.nextInt();

                availibleUnits[i][1] = bathrooms;

                availibleUnits[i][2] = 1;

                populated++;
            }
        }
    }


    public static void SearchName(String[] owner, int[][] availibleUnits, Scanner input) {

        int total = 0;
        String name;

        System.out.println("Enter last name to search for rooms by: ");

        name = input.next();
        name = name.toUpperCase();

        for (int i = 0; i < owner.length; i++) {

            if (name.equals(owner[i])) {

                System.out.println("\nRoom found!");
                System.out.printf("\nNumber of bedrooms: %d.", availibleUnits[i][0]);
                System.out.printf("\nNumber of bathrooms: %d.", availibleUnits[i][1]);

                if (availibleUnits[i][2] == 1) {
                    System.out.println("\nAvailible?: Yes.");
                }
                else {
                    System.out.println("\nAvailible?: No.");
                }

                total++;
            }
        }

        System.out.println("Total rooms found: " + total + ".");
    }


    public static void SearchBedBath(int[][] availibleUnits, String[] owner, Scanner input) {

        int bedrooms;
        int bathrooms;
        int total = 0;

        System.out.println("Enter desired number of bedrooms.");
        bedrooms = input.nextInt();

        System.out.println("\nEnter desired number of bathrooms.");
        bathrooms = input.nextInt();

        for (int i = 0; i < availibleUnits.length; i++) {

            // search through rooms

            if (availibleUnits[i][0] == bedrooms &&
                availibleUnits[i][1] == bathrooms &&
                availibleUnits[i][2] == 1) {

                System.out.println("Room found! It is owned by: " + owner[i] + ".");
                total++;
            }
        }

        System.out.println("Total available rooms found: " + total + ".");
    }


    public static void RentRequest(String[][] renter, int[][] renterRequest,
            String renterName, Scanner input) {

        int bedrooms;
        int bathrooms;

        // check for available slots

        for (int i = 0; i < renter.length; i++) {

            if (renter[i][0] == null) {

                System.out.println("Slot found!");

                renter[i][0] = renterName;

                System.out.println("Hello " + renterName
                        + " please fill out the instructions to set up your room.");

                System.out.println("Enter desired number of bedrooms.");
                bedrooms = input.nextInt();

                renterRequest[i][0] = bedrooms;

                System.out.println("\nEnter desired number of bathrooms.");
                bathrooms = input.nextInt();

                renterRequest[i][1] = bathrooms;

                renterRequest[i][2] = 1;

                System.out.println("\nGot it! creating request for room!");

                return;
            }
        }

        System.out.println("Query full, request again later");
    }


    public static void RentRelease(int[][] renterRequest, String[][] renter,
            String name, Scanner input) {

        int bedrooms;
        int bathrooms;

        System.out.println("To release a room enter the number of bedrooms and bathrooms of said room.");

        System.out.println("Enter room's number of bedrooms.");
        bedrooms = input.nextInt();

        System.out.println("\nEnter room's number of bathrooms.");
        bathrooms = input.nextInt();

        for (int i = 0; i < renter.length; i++) {

            // find renter and their currently assigned unit

            if (renter[i][0] != null &&
                renter[i][0].equals(name) &&
                renter[i][1] != null &&
                renterRequest[i][0] == bedrooms &&
                renterRequest[i][1] == bathrooms &&
                renterRequest[i][2] == 0) {

                renterRequest[i][2] = 2;

                System.out.println("Room pending release!");
                return;
            }
        }

        System.out.println("No rooms to be released!");
    }


    public static void FillRequests(String[][] renter, String[] owner,
            int[][] renterRequest, int[][] availibleUnits) {

        /* scan through renter names then the corresponding request
         * and match to available unit with corresponding bedrooms and bathrooms
         * assign owner name to renter name array */

        boolean requestFilled = false;

        // i - for index of named registries
        // j - for index of available units

        for (int i = 0; i < renter.length; i++) {

            // check if renter has an active request and no assigned owner

            if (renter[i][0] != null &&
                renter[i][1] == null &&
                renterRequest[i][2] == 1) {

                for (int j = 0; j < availibleUnits.length; j++) {

                    // check for a match of bedrooms, bathrooms and availability

                    if (availibleUnits[j][0] == renterRequest[i][0] &&
                        availibleUnits[j][1] == renterRequest[i][1] &&
                        availibleUnits[j][2] == 1) {

                        renter[i][1] = owner[j];

                        availibleUnits[j][2] = 0;

                        renterRequest[i][2] = 0;

                        System.out.printf("\nRenter: %s, has been assigned owner: %s",
                                renter[i][0], renter[i][1]);

                        requestFilled = true;

                        break;
                    }
                }
            }
        }

        if (requestFilled == false) {
            System.out.println("No new rooms have been assigned!");
        }
    }


    public static void FillReleases(String[][] renter, int[][] renterRequest,
            int[][] availibleUnits) {

        boolean deleted = false;

        // scan through renterRequest array looking for request pending release

        for (int i = 0; i < renter.length; i++) {

            if (renter[i][0] != null && renterRequest[i][2] == 2) {

                // search for the corresponding unit

                for (int j = 0; j < availibleUnits.length; j++) {

                    if (availibleUnits[j][0] == renterRequest[i][0] &&
                        availibleUnits[j][1] == renterRequest[i][1] &&
                        availibleUnits[j][2] == 0 &&
                        renter[j] != null) {

                        // confirm that the unit belongs to the renter's assigned owner
                        // owner names are stored in the renter array

                        if (renter[i][1] != null) {

                            availibleUnits[j][2] = 1;

                            System.out.printf("\nReleased %s's room, owned by %s.",
                                    renter[i][0], renter[i][1]);

                            renter[i][0] = null;
                            renter[i][1] = null;

                            renterRequest[i][0] = 0;
                            renterRequest[i][1] = 0;
                            renterRequest[i][2] = 0;

                            deleted = true;

                            break;
                        }
                    }
                }
            }
        }

        if (deleted == false) {
            System.out.println("No rooms released!");
        }
    }


    public static void DebugPopulate(int[][] availibleUnits, String[] owner) {

        owner[0] = "SMITH";
        availibleUnits[0][0] = 2;
        availibleUnits[0][1] = 1;
        availibleUnits[0][2] = 1;

        owner[1] = "JOHNSON";
        availibleUnits[1][0] = 3;
        availibleUnits[1][1] = 2;
        availibleUnits[1][2] = 1;

        owner[2] = "SMITH";
        availibleUnits[2][0] = 1;
        availibleUnits[2][1] = 1;
        availibleUnits[2][2] = 1;

        owner[3] = "LEE";
        availibleUnits[3][0] = 2;
        availibleUnits[3][1] = 2;
        availibleUnits[3][2] = 1;

        owner[4] = "PEREZ";
        availibleUnits[4][0] = 3;
        availibleUnits[4][1] = 2;
        availibleUnits[4][2] = 1;

        owner[5] = "JOHNSON";
        availibleUnits[5][0] = 1;
        availibleUnits[5][1] = 1;
        availibleUnits[5][2] = 1;

        owner[6] = "LEE";
        availibleUnits[6][0] = 4;
        availibleUnits[6][1] = 3;
        availibleUnits[6][2] = 1;

        owner[7] = "SMITH";
        availibleUnits[7][0] = 2;
        availibleUnits[7][1] = 1;
        availibleUnits[7][2] = 1;

        owner[8] = "PEREZ";
        availibleUnits[8][0] = 3;
        availibleUnits[8][1] = 1;
        availibleUnits[8][2] = 1;
    }

}
