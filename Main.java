import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //passenger 1 object is created
        PassengerInterface passenger1 = new Passenger();

        //getting input of passenger from the terminal
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of seats:");
        Byte seat1 = new Byte(sc.nextLine());
        passenger1.setNoOfSeats(seat1);
        System.out.println("Enter the compartment(Ac/NonAc):");
        String compartment1 = sc.nextLine();
        passenger1.setTypeOfCompartment(compartment1);

        //if statement to route
        if (compartment1.equals("Ac")) {
            //we have to print the pattern to the passenger
            //creating a 2D array with the datatype it's gonna store
            int[][] acComp = new int[6][6];
            acComp[0] = new int[]{1, 2, 3, 4, 5, 6};//in the index of 1st row it's gonna be these num
            for (int i = 0; i < acComp.length; i++) {
                //to  print char
                if (i != 0) {
                    System.out.print((char) (65 + i - 1));
                    System.out.print(" ");
                }
                for (int j = 0; j < acComp.length; j++) {
                    if (i == 0 && j == 0) {
                        System.out.print("  ");
                    }
                    System.out.print(acComp[i][j]);
                    System.out.print(" ");
                }
                System.out.println();
            }

            //getting seats from the user in terminal until the user seat count

            for (int i = 0; i < passenger1.getNoOfSeats(); i++) {
                boolean isValidSeat = false;
                boolean isAlreadyBooked = false;
                while (!isValidSeat || !isAlreadyBooked) {
                    try {
                        System.out.println("Enter The Row and Seat:");
                        String row = sc.nextLine();
                        char[] ch = row.toCharArray();
                        int finalRow = ch[0] - 65;
                        Byte seat = new Byte(String.valueOf(ch[1]));
                        int finalSeat = seat.intValue() - 1;
                        if (acComp[finalRow + 1][finalSeat] == 1) {
                            isAlreadyBooked = true;
                            System.out.println("This is already booked");
                        }
                        acComp[finalRow + 1][finalSeat] = 1;
                        isValidSeat = true;
                        isAlreadyBooked = true;
                    } catch (Exception e) {
                        System.out.println("This is invalid seat,please enter a valid seat");
                        isValidSeat = false;
                    }
                }
            }
            AcCompartmentInterface ac = new AcCompartment("SV123", 1000, passenger1);//passenger1 is done here to inform
            System.out.println("================Passenger 1=================");
            System.out.println("Booking Id:");
            System.out.println(ac.getBookedId());
            ac.ticketPrice();
        } else if (compartment1.equals("NonAc")) {

            //if statement to route
            if (compartment1.equals("NonAc")) {
                //we have to print the pattern to the passenger
                //creating a 2D array with the datatype it's gonna store
                int[][] acComp = new int[6][6];
                acComp[0] = new int[]{1, 2, 3, 4, 5, 6};//in the index of 1st row it's gonna be these num
                for (int i = 0; i < acComp.length; i++) {
                    //to  print char
                    if (i != 0) {
                        System.out.print((char) (65 + i - 1));
                        System.out.print(" ");
                    }
                    for (int j = 0; j < acComp.length; j++) {
                        if (i == 0 && j == 0) {
                            System.out.print("  ");
                        }
                        System.out.print(acComp[i][j]);
                        System.out.print(" ");
                    }
                    System.out.println();
                }

                //getting seats from the user in terminal until the user seat count

                for (int i = 0; i < passenger1.getNoOfSeats(); i++) {
                    boolean isValidSeat = false;
                    boolean isAlreadyBooked = false;
                    while (!isValidSeat || !isAlreadyBooked) {
                        try {
                            System.out.println("Enter The Row and Seat:");
                            String row = sc.nextLine();
                            char[] ch = row.toCharArray();
                            int finalRow = ch[0] - 65;
                            Byte seat = new Byte(String.valueOf(ch[1]));
                            int finalSeat = seat.intValue() - 1;
                            if (acComp[finalRow + 1][finalSeat] == 1) {
                                isAlreadyBooked = true;
                                System.out.println("This is already booked");
                            }
                            acComp[finalRow + 1][finalSeat] = 1;
                            isValidSeat = true;
                            isAlreadyBooked = true;
                        } catch (Exception e) {
                            System.out.println("This is invalid seat,please enter a valid seat");
                            isValidSeat = false;
                        }
                    }
                }


                NonAcCompartmentInterface nonAc = new NonAcCompartment("YS123", 700, passenger1);
                System.out.println("================Passenger 1=================");
                System.out.println("Booking Id:");
                System.out.println(nonAc.getBookedId());
                nonAc.ticketPrice();
            } else {
                System.out.println("Invalid Compartment");
            }
        }


        //passenger 2 object is created
        PassengerInterface passenger2 = new Passenger();

        System.out.println("Enter the number of seats:");
        Byte seat2 = new Byte(sc.nextLine());
        passenger2.setNoOfSeats(seat2);
        System.out.println("Enter the compartment(Ac/NonAc):");
        String compartment2 = sc.nextLine();
        passenger2.setTypeOfCompartment(compartment2);

        //if statement to route
        if (compartment2.equals("Ac")) {
            //we have to print the pattern to the passenger
            //creating a 2D array with the datatype it's gonna store
            int[][] acComp = new int[6][6];
            acComp[0] = new int[]{1, 2, 3, 4, 5, 6};//in the index of 1st row it's gonna be these num
            for (int i = 0; i < acComp.length; i++) {
                //to  print char
                if (i != 0) {
                    System.out.print((char) (65 + i - 1));
                    System.out.print(" ");
                }
                for (int j = 0; j < acComp.length; j++) {
                    if (i == 0 && j == 0) {
                        System.out.print("  ");
                    }
                    System.out.print(acComp[i][j]);
                    System.out.print(" ");
                }
                System.out.println();
            }

            //getting seats from the user in terminal until the user seat count

            for (int i = 0; i < passenger2.getNoOfSeats(); i++) {
                boolean isValidSeat = false;
                boolean isAlreadyBooked = false;
                while (!isValidSeat || !isAlreadyBooked) {
                    try {
                        System.out.println("Enter The Row and Seat:");
                        String row = sc.nextLine();
                        char[] ch = row.toCharArray();
                        int finalRow = ch[0] - 65;
                        Byte seat = new Byte(String.valueOf(ch[1]));
                        int finalSeat = seat.intValue() - 1;
                        if (acComp[finalRow + 1][finalSeat] == 1) {
                            isAlreadyBooked = true;
                            System.out.println("This is already booked");
                        }
                        acComp[finalRow + 1][finalSeat] = 1;
                        isValidSeat = true;
                        isAlreadyBooked = true;
                    } catch (Exception e) {
                        System.out.println("This is invalid seat,please enter a valid seat");
                        isValidSeat = false;
                    }
                }
            }

            AcCompartmentInterface ac = new AcCompartment("SV123", 1000, passenger2);
            System.out.println("================Passenger 2=================");
            System.out.println("Booking Id:");
            System.out.println(ac.getBookedId());
            ac.ticketPrice();


        } else if (compartment2.equals("NonAc")) {
            //if statement to route
            if (compartment1.equals("NonAc")) {
                //we have to print the pattern to the passenger
                //creating a 2D array with the datatype it's gonna store
                int[][] acComp = new int[6][6];
                acComp[0] = new int[]{1, 2, 3, 4, 5, 6};//in the index of 1st row it's gonna be these num
                for (int i = 0; i < acComp.length; i++) {
                    //to  print char
                    if (i != 0) {
                        System.out.print((char) (65 + i - 1));
                        System.out.print(" ");
                    }
                    for (int j = 0; j < acComp.length; j++) {
                        if (i == 0 && j == 0) {
                            System.out.print("  ");
                        }
                        System.out.print(acComp[i][j]);
                        System.out.print(" ");
                    }
                    System.out.println();
                }

                //getting seats from the user in terminal until the user seat count

                for (int i = 0; i < passenger2.getNoOfSeats(); i++) {
                    boolean isValidSeat = false;
                    boolean isAlreadyBooked = false;
                    while (!isValidSeat || !isAlreadyBooked) {
                        try {
                            System.out.println("Enter The Row and Seat:");
                            String row = sc.nextLine();
                            char[] ch = row.toCharArray();
                            int finalRow = ch[0] - 65;
                            Byte seat = new Byte(String.valueOf(ch[1]));
                            int finalSeat = seat.intValue() - 1;
                            if (acComp[finalRow + 1][finalSeat] == 1) {
                                isAlreadyBooked = true;
                                System.out.println("This is already booked");
                            }
                            acComp[finalRow + 1][finalSeat] = 1;
                            isValidSeat = true;
                            isAlreadyBooked = true;
                        } catch (Exception e) {
                            System.out.println("This is invalid seat,please enter a valid seat");
                            isValidSeat = false;
                        }
                    }

                }
                NonAcCompartmentInterface nonAc = new NonAcCompartment("YS123", 700, passenger2);
                System.out.println("================Passenger 2=================");
                System.out.println("Booking Id:");
                System.out.println(nonAc.getBookedId());
                nonAc.ticketPrice();
            } else {
                System.out.println("Invalid Compartment");
            }
        }
    }
}
