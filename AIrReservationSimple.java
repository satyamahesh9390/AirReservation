package air;
import air.heading;

import java.util.*;
import java.time.LocalDate;
import java.time.LocalTime;
import air.load;
class User {
    String username;
    String password;

    User() {
        username = "";
        password = "";
    }

    User(String u, String p) {
        username = u;
        password = p;
    }
}

class Flight {
    String flightNumber;
    String source;
    String destination;
    double price;
    int seats;

    Flight(String fno, String src, String dest, double price, int seats) {
        this.flightNumber = fno;
        this.source = src;
        this.destination = dest;
        this.price = price;
        this.seats = seats;
    }

    void show() {
        System.out.printf("\033[1;36m%-10s %-15s %-15s ₹%-10.2f %-10d\033[0m\n",
                flightNumber, source, destination, price, seats);
    }
}

class Ticket extends load {
    String name;
    String flightNumber;
    LocalDate date;
    double amount;
    boolean paid;

    Ticket() {
        name = "";
        flightNumber = "";
        date = null;
        amount = 0;
        paid = false;
    }

    void displayBill(Flight f) {
        String gstNumber = "GSTIN: 29ABCDE1234F2Z7";
        String branch = "Booking Office: Chennai Main Branch";
        double gstRate = 0.18; // 18% GST
        double gstAmount = amount * gstRate;
        double totalAmount = amount + gstAmount;
        LocalTime time = LocalTime.now();
        ding();

        System.out.println("\n\033[1;32m============================================================================\033[0m");
        System.out.println("\033[1;35m                        ✈ AIR INDIA TICKET BILL ✈\033[0m");
        System.out.println("\033[1;32m==============================================================================\033[0m");
        System.out.println("Passenger Name  : " + name);
        System.out.println("Flight Number   : " + f.flightNumber);
        System.out.println("Route           : " + f.source + " → " + f.destination);
        System.out.println("Travel Date     : " + date);
        System.out.println("Booking Time    : " + time.withNano(0));
        System.out.println("-----------------------------------------------------------------------------");
        System.out.printf("Base Fare        : ₹%.2f\n", amount);
        System.out.printf("GST (18%%)        : ₹%.2f\n", gstAmount);
        System.out.println("-----------------------------------------------------------------------------");
        System.out.printf("Total Amount     : ₹%.2f\n", totalAmount);
        System.out.println("------------------------------------------------------------------------------");
        System.out.println(gstNumber);
        System.out.println(branch);
        System.out.println("Invoice ID       : INV" + (int)(Math.random()*1000000));
        System.out.println("Date of Invoice  : " + LocalDate.now());
        System.out.println("--------------------------------------------------------------");
        System.out.println("\033[1;34mNOTE:\033[0m This is a computer-generated invoice and does not require a signature.");
        System.out.println("\033[1;32m====================================================================\033[0m\n");
    }
}

public class AIrReservationSimple {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        User[] users = new User[10];
        for (int i = 0; i < users.length; i++) users[i] = new User();

        Flight[] flights = {
            new Flight("AI101", "Delhi", "Mumbai", 5500, 10),
            new Flight("AI102", "Chennai", "Bangalore", 3000, 15),
            new Flight("AI103", "Kolkata", "Hyderabad", 4500, 5),
            new Flight("AI104", "Pune", "Goa", 2500, 8),
            new Flight("AI105", "Delhi", "Chennai", 6200, 12),
            new Flight("AI106", "Mumbai", "Kolkata", 5800, 9),
            new Flight("AI107", "Hyderabad", "Delhi", 4900, 14)
        };

        Ticket[] tickets = new Ticket[20];
        for (int i = 0; i < tickets.length; i++) tickets[i] = new Ticket();

        int userCount = 0, ticketCount = 0;
        String currentUser = "";
        int vist = 0;

        while (true) {
            if (vist == 0) {
                heading.heee();
                vist++;
            }

            System.out.println("\n\033[1;33m============================================================\033[0m");
            System.out.println("\033[1;35m           ✈ AIR RESERVATION LOGIN MENU ✈                   \033[0m");
            System.out.println("\033[1;33m==============================================================\033[0m");
            System.out.println("\033[1;34m1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit\033[0m");
            System.out.print("\nEnter your choice: ");
            int c = sc.nextInt();
            sc.nextLine();

            if (c == 1) {
                System.out.print("Enter username: ");
                String uname = sc.nextLine();
                System.out.print("Enter password: ");
                String pass = sc.nextLine();
                boolean exists = false;
                for (int i = 0; i < userCount; i++) {
                    if (users[i].username.equalsIgnoreCase(uname)) exists = true;
                }
                if (exists)
                    System.out.println("\033[1;31mUser already exists!\033[0m");
                else {
                    if (userCount < users.length) {
                        users[userCount++] = new User(uname, pass);
                        System.out.println("\033[1;32mRegistration successful!\033[0m");
                    } else {
                        System.out.println("\033[1;31mUser storage full. Cannot register more users.\033[0m");
                    }
                }
            } 
            else if (c == 2) {
                System.out.print("Enter username: ");
                String uname = sc.nextLine();
                System.out.print("Enter password: ");
                String pass = sc.nextLine();
                boolean logged = false;

                for (int i = 0; i < userCount; i++) {
                    if (users[i].username.equals(uname)) {
                        if (users[i].password.equals(pass)) {
                            logged = true;
                            currentUser = uname;
                            System.out.println("\033[1;32mLogin successful! Welcome, " + currentUser + ".\033[0m");
                            break;
                        } else {
                            System.out.println("\033[1;31mWrong password!\033[0m");
                            System.out.print("Press 1 for Forgot Password or any other key to cancel: ");
                            int choice;
                            try {
                                choice = sc.nextInt();
                            } catch (InputMismatchException ime) {
                                sc.nextLine();
                                choice = -1;
                            }
                            sc.nextLine();

                            if (choice == 1) {
                                int otp = (int)(Math.random() * 9000) + 1000;
                                System.out.println("\033[1;36mYour OTP is: " + otp + "\033[0m");
                                System.out.print("Enter OTP: ");
                                int entered = sc.nextInt();
                                sc.nextLine();

                                if (entered == otp) {
                                    System.out.print("Enter new password: ");
                                    String newPass = sc.nextLine();
                                    users[i].password = newPass;
                                    logged = true;
                                    currentUser = uname;
                                    System.out.println("\033[1;32mPassword updated successfully! You are now logged in as " + currentUser + ".\033[0m");
                                    break;
                                } else {
                                    System.out.println("\033[1;31mIncorrect OTP. Returning to main menu.\033[0m");
                                }
                            } else {
                                System.out.println("\033[1;31mReturning to main menu.\033[0m");
                            }
                            break;
                        }
                    }
                }

                if (!logged) {
                    System.out.println("\033[1;31mInvalid username or password. Returning to main menu...\033[0m");
                    continue;
                }

                // Main menu after login
                while (true) {
                    System.out.println("\n\033[1;33m=============================================================\033[0m");
                    System.out.println("\033[1;35m          ✈ AIR RESERVATION MENU ✈                        \033[0m");
                    System.out.println("\033[1;33m===============================================================\033[0m");
                    System.out.println("\033[1;34m1. View Flights");
                    System.out.println("2. Book Ticket");
                    System.out.println("3. Cancel Ticket");
                    System.out.println("4. Reschedule Ticket");
                    System.out.println("5. View My Tickets");
                    System.out.println("6. Logout\033[0m");
                    System.out.print("\nEnter your choice: ");
                    int ch = sc.nextInt();
                    sc.nextLine();

                    if (ch == 1) {
                        System.out.println("\n\033[1;36mAvailable Flights:\033[0m");
                        System.out.printf("\033[1;36m%-10s %-15s %-15s %-10s %-10s\033[0m\n",
                                "FlightNo", "Source", "Destination", "Price", "Seats");
                        for (Flight f : flights) f.show();
                    } 
                    else if (ch == 2) {
                        System.out.print("Enter flight number: ");
                        String fn = sc.nextLine();
                        int pos = -1;
                        for (int i = 0; i < flights.length; i++)
                            if (flights[i].flightNumber.equalsIgnoreCase(fn)) pos = i;
                        if (pos == -1) {
                            System.out.println("\033[1;31mFlight not found!\033[0m");
                            continue;
                        }
                        if (flights[pos].seats <= 0) {
                            System.out.println("\033[1;31mNo seats available!\033[0m");
                            continue;
                        }

                        System.out.print("Enter journey date (YYYY-MM-DD): ");
                        LocalDate d;
                        try {
                            d = LocalDate.parse(sc.nextLine());
                            int year = d.getYear();
                            if (year > 2025 || year<2023) {
                                System.out.println("\033[1;31mInvalid year! Journey date must be between 2023 and 2025.\033[0m");
                                continue;
                            }
                        } catch (Exception e) {
                            System.out.println("\033[1;31mInvalid date format. Use YYYY-MM-DD.\033[0m");
                            continue;
                        }

                        System.out.println("\033[1;33mTotal Fare: ₹" + flights[pos].price + "\033[0m");

                        System.out.println("\nChoose payment method:");
                        System.out.println("1. UPI ");
                        System.out.println("2. Card ");
                        System.out.print("Enter choice (1 or 2): ");
                        int payMethod = sc.nextInt();
                        sc.nextLine();

                        boolean paymentOk = false;
                        if (payMethod == 1) {
                            System.out.print("Enter UPI ID (ex: 998xxxxxxx@ybl): range 10 to 13  ");
                            String upi = sc.nextLine().trim();
                            if (upi.isEmpty()) {
                                System.out.println("\033[1;31mUPI cannot be empty. Payment cancelled.\033[0m");
                                continue;
                            }
                            if (upi.length() < 10 || upi.length() > 14) {
                                System.out.println("\033[1;31mUPI ID length must be between 10 and 13 characters. Payment cancelled.\033[0m");
                                continue;
                            }
                            if (!Character.isDigit(upi.charAt(0))) {
                                System.out.println("\033[1;31mInvalid UPI. It must start with a digit. Payment cancelled.\033[0m");
                                continue;
                            }
                            System.out.print("Proceed to payment? (yes/no): ");
                            String pay = sc.nextLine();
                            if (pay.equalsIgnoreCase("yes")) paymentOk = true;
                            else System.out.println("\033[1;31mPayment cancelled.\033[0m");
                        } 
                        else if (payMethod == 2) {
                            System.out.print("Enter card number (16 digits): ");
                            String card = sc.nextLine().trim();
                            if (!card.matches("\\d+")) {
                                System.out.println("\033[1;31mInvalid card number. Digits only!\033[0m");
                                continue;
                            }
                            if (card.length() != 16) {
                                System.out.println("\033[1;31mCard must be 16 digits. Payment cancelled.\033[0m");
                                continue;
                            }
                            System.out.print("Proceed to payment? (yes/no): ");
                            String pay = sc.nextLine();
                            if (pay.equalsIgnoreCase("yes")) paymentOk = true;
                            else System.out.println("\033[1;31mPayment cancelled.\033[0m");
                        } 
                        else {
                            System.out.println("\033[1;31mInvalid payment method selected. Payment cancelled.\033[0m");
                            continue;
                        }

                        if (paymentOk) {
                            tickets[ticketCount].name = currentUser;
                            tickets[ticketCount].flightNumber = fn;
                            tickets[ticketCount].date = d;
                            tickets[ticketCount].amount = flights[pos].price;
                            tickets[ticketCount].paid = true;
                            flights[pos].seats--;
                            tickets[ticketCount].displayBill(flights[pos]);
                            ticketCount++;
                        }
                    } 
                    else if (ch == 3) {
                        System.out.print("Enter the travel date of the ticket to cancel (YYYY-MM-DD): ");
                        String cancelDateStr = sc.nextLine();

                        LocalDate cancelDate;
                        try {
                            cancelDate = LocalDate.parse(cancelDateStr);
                        } catch (Exception e) {
                            System.out.println("\033[1;31mInvalid date format. Use YYYY-MM-DD.\033[0m");
                            continue;
                        }

                        boolean found = false;

                        for (int i = 0; i < ticketCount; i++) {
                            // Match username + date + paid ticket
                            if (tickets[i].name.equals(currentUser) &&
                                tickets[i].paid &&
                                tickets[i].date.equals(cancelDate)) {

                                // Restore seat in flight
                                for (Flight fl : flights) {
                                    if (fl.flightNumber.equals(tickets[i].flightNumber)) {
                                        fl.seats++;
                                        break;
                                    }
                                }

                                // Remove ticket
                                tickets[i] = new Ticket();
                                found = true;

                                System.out.println("\033[1;31mTicket for " + cancelDate + " cancelled successfully!\033[0m");
                                break;
                            }
                        }

                        if (!found) {
                            System.out.println("\033[1;31mNo ticket found on that date!\033[0m");
                        }
                    }

                    else if (ch == 4) {
                        boolean found = false;

                        System.out.print("Enter your previous travel date (YYYY-MM-DD): ");
                        String oldDateStr = sc.nextLine();

                        LocalDate oldDate;
                        try {
                            oldDate = LocalDate.parse(oldDateStr);
                        } catch (Exception e) {
                            System.out.println("\033[1;31mInvalid date format. Use YYYY-MM-DD.\033[0m");
                            continue;
                        }

                        // Search for ticket with matching date + username
                        int ticketIndex = -1;
                        for (int i = 0; i < ticketCount; i++) {
                            if (tickets[i].name.equals(currentUser) && tickets[i].paid 
                                && tickets[i].date.equals(oldDate)) {
                                ticketIndex = i;
                                found = true;
                                break;
                            }
                        }

                        if (!found) {
                            System.out.println("\033[1;31mNo ticket found with that previous date!\033[0m");
                            continue;
                        }

                        System.out.print("Enter the new date (YYYY-MM-DD): ");
                        try {
                            LocalDate newDate = LocalDate.parse(sc.nextLine());

                            // Validate date range
                            int year = newDate.getYear();
                            if (year > 2025 || year < 2023) {
                                System.out.println("\033[1;31mInvalid year! Must be between 2023 and 2025.\033[0m");
                                continue;
                            }

                            // Update ticket
                            tickets[ticketIndex].date = newDate;
                            System.out.println("\033[1;32mTicket rescheduled successfully!\033[0m");

                        } catch (Exception e) {
                            System.out.println("\033[1;31mInvalid date format. Use YYYY-MM-DD.\033[0m");
                        }
                    }

                    else if (ch == 5) {
                        boolean empty = true;
                        for (int i = 0; i < ticketCount; i++) {
                            if (tickets[i].name.equals(currentUser) && tickets[i].paid) {
                                empty = false;
                                System.out.println("\033[1;36mFlight: " + tickets[i].flightNumber +
                                        " | Date: " + tickets[i].date +
                                        " | Fare: ₹" + tickets[i].amount + "\033[0m");
                            }
                        }
                        if (empty) System.out.println("\033[1;31mNo tickets booked yet!\033[0m");
                    } 
                    else if (ch == 6) {
                        System.out.println("\033[1;35mLogged out successfully.\033[0m");
                        break;
                    } 
                    else {
                        System.out.println("\033[1;31mInvalid choice!\033[0m");
                    }
                }
            } 
            else if (c == 3) {
                System.out.println("\033[1;35mThank you for using Air Reservation System! ✈\033[0m");
                break;
            } 
            else {
                System.out.println("\033[1;31mInvalid choice!\033[0m");
            }
        }
        sc.close();
    }
}
