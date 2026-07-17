package Railway;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

class Passenger {
    String name;
    int age;
    String gender;

    Passenger(String name, int age, String gender) {
        this.name = name;
        this.age = age;
        this.gender = gender;
    }
}

class Train {
    String trainNumber;
    String trainName;
    String source;
    String destination;
    String arrivalTime;
    String platformNumber;
    int availableSeats;

    Train(String trainNumber, String trainName, String source, String destination,
          String arrivalTime, String platformNumber, int availableSeats) {
        this.trainNumber = trainNumber;
        this.trainName = trainName;
        this.source = source;
        this.destination = destination;
        this.arrivalTime = arrivalTime;
        this.platformNumber = platformNumber;
        this.availableSeats = availableSeats;
    }

    boolean bookSeat() {
        if (availableSeats > 0) {
            availableSeats--;
            return true;
        }
        return false;
    }

    void cancelSeat() {
        availableSeats++;
    }
}

class Ticket {
    String ticketId;
    String pnrNumber;
    String bookedBy;
    Passenger passenger;
    Train train;
    LocalDate journeyDate;
    String seatType;
    double fare;

    Ticket(String ticketId, String pnrNumber, String bookedBy, Passenger passenger,
           Train train, LocalDate journeyDate, String seatType, double fare) {
        this.ticketId = ticketId;
        this.pnrNumber = pnrNumber;
        this.bookedBy = bookedBy;
        this.passenger = passenger;
        this.train = train;
        this.journeyDate = journeyDate;
        this.seatType = seatType;
        this.fare = fare;
    }

    void displayTicket() {
        System.out.println("\n------------------------------------------");
        System.out.println("              RAILWAY E-TICKET");
        System.out.println("------------------------------------------");
        System.out.println("PNR Number      : " + pnrNumber);
        System.out.println("Ticket ID       : " + ticketId);
        System.out.println("Booked By       : " + bookedBy);
        System.out.println("Passenger Name  : " + passenger.name);
        System.out.println("Age / Gender    : " + passenger.age + " / " + passenger.gender);
        System.out.println("Train Number    : " + train.trainNumber);
        System.out.println("Train Name      : " + train.trainName);
        System.out.println("Route           : " + train.source + " to " + train.destination);
        System.out.println("Journey Date    : " + journeyDate);
        System.out.println("Arrival Time    : " + train.arrivalTime);
        System.out.println("Platform Number : " + train.platformNumber);
        System.out.println("Seat Type       : " + seatType);
        System.out.println("Fare            : Rs. " + fare);
        System.out.println("------------------------------------------");
    }
}

public class RailwayReservationSystem {

    static final Scanner scanner = new Scanner(System.in);

    static int ticketCounter = 1001;
    static long pnrCounter = 9876543210L;

    static final List<Train> trains = new ArrayList<>();
    static final Map<String, Ticket> bookedTickets = new LinkedHashMap<>();

    public static void main(String[] args) {
        addTrains();

        System.out.println("========================================");
        System.out.println("   WELCOME TO RAILWAY RESERVATION SYSTEM");
        System.out.println("========================================");

        int choice;
        do {
            System.out.println("\n1. Book Ticket");
            System.out.println("2. Cancel Ticket");
            System.out.println("3. View All Booked Tickets");
            System.out.println("4. Exit");

            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    bookTickets();
                    break;
                case 2:
                    cancelTicket();
                    break;
                case 3:
                    viewAllBookedTickets();
                    break;
                case 4:
                    System.out.println("Thank you for using Railway Reservation System.");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 4);

        scanner.close();
    }

    static void addTrains() {
        trains.add(new Train("12001", "Shatabdi Express",
                "Bengaluru", "Chennai", "06:30 AM", "Platform 1", 100));

        trains.add(new Train("12002", "Mysuru Express",
                "Bengaluru", "Mysuru", "08:00 AM", "Platform 3", 80));

        trains.add(new Train("12003", "Kaveri Express",
                "Chennai", "Bengaluru", "07:15 PM", "Platform 2", 120));

        trains.add(new Train("12004", "Karnataka Express",
                "Bengaluru", "Delhi", "09:30 PM", "Platform 5", 150));

        trains.add(new Train("12005", "Brindavan Express",
                "Bengaluru", "Chennai", "03:40 PM", "Platform 4", 90));

        trains.add(new Train("12006", "Chamundi Express",
                "Mysuru", "Bengaluru", "05:00 PM", "Platform 2", 110));

        trains.add(new Train("12007", "Rajdhani Express",
                "Bengaluru", "Mumbai", "08:30 PM", "Platform 6", 140));

        trains.add(new Train("12008", "Udyan Express",
                "Mumbai", "Bengaluru", "07:45 AM", "Platform 1", 130));

        trains.add(new Train("12009", "Intercity Express",
                "Chennai", "Hyderabad", "09:00 AM", "Platform 3", 100));

        trains.add(new Train("12010", "Gol Gumbaz Express",
                "Bengaluru", "Hyderabad", "10:15 PM", "Platform 7", 120));
        
        trains.add(new Train("12011", "Chennai Express",
                "Bengaluru", "Chennai", "07:30 AM", "Platform 1", 100));

        trains.add(new Train("12212", "Mysuru Express",
                "Bengaluru", "Mysuru", "10:00 AM", "Platform 3", 80));

        trains.add(new Train("12013", "Panchaganga Express",
                "Chennai", "Bengaluru", "06:15 PM", "Platform 2", 120));

        trains.add(new Train("12014", "Karnataka Express",
                "Bengaluru", "Delhi", "06:30 AM", "Platform 5", 150));
        
        trains.add(new Train("12627","Karnataka Express",
        		"Bangalore","Delhi","08:30 AM","Platform 2",350));

        trains.add(new Train("12628","Shatabdi Express",
                "Bengaluru","Mysuru","06:00 AM","Platform 6",650));

        trains.add(new Train("16535","Gol Gumbaz Express",
        		"Bengaluru","Hubli","10:15 AM","Platform 4",100));

        trains.add(new Train("17392","Hubli Express",
        		"Hubli","Bangaluru","07:00 AM","Platform 1",110));

        trains.add(new Train("22691","Rajdhani Express",
                "Bengaluru","Mumbai","09:45 PM","Platform 1",180));
    }

    static void bookTickets() {
        System.out.println("\n--- BOOK TICKET ---");

        // Only the person booking must be at least 18.
        String bookerName = readString("Name of person booking the ticket: ");

        int bookerAge;
        do {
            bookerAge = readInt("Age of booking person: ");
            if (bookerAge < 18) {
                System.out.println("Only a person aged 18 or above can book tickets.");
            }
        } while (bookerAge < 18);

        String source = readString("Enter source: ");
        String destination = readString("Enter destination: ");

        List<Train> matchingTrains = new ArrayList<>();

        for (Train train : trains) {
            if (train.source.equalsIgnoreCase(source)
                    && train.destination.equalsIgnoreCase(destination)) {
                matchingTrains.add(train);
            }
        }

        if (matchingTrains.isEmpty()) {
            System.out.println("No trains found from " + source + " to " + destination + ".");
            return;
        }

        System.out.println("\nAvailable Trains:");
        for (int i = 0; i < matchingTrains.size(); i++) {
            Train train = matchingTrains.get(i);

            System.out.println((i + 1) + ". Train No: " + train.trainNumber
                    + " | " + train.trainName
                    + " | Arrival: " + train.arrivalTime
                    + " | " + train.platformNumber
                    + " | Available Seats: " + train.availableSeats);
        }

        int trainChoice;
        do {
            trainChoice = readInt("Select a train: ");
            if (trainChoice < 1 || trainChoice > matchingTrains.size()) {
                System.out.println("Invalid train selection.");
            }
        } while (trainChoice < 1 || trainChoice > matchingTrains.size());

        Train selectedTrain = matchingTrains.get(trainChoice - 1);
        LocalDate journeyDate = getJourneyDate();

        System.out.println("\nSeat Types:");
        System.out.println("1. General - Rs. 200");
        System.out.println("2. Sleeper - Rs. 500");
        System.out.println("3. AC - Rs. 1200");

        int seatChoice;
        do {
            seatChoice = readInt("Choose seat type: ");
        } while (seatChoice < 1 || seatChoice > 3);

        String seatType;
        double fare;

        if (seatChoice == 1) {
            seatType = "General";
            fare = 200;
        } else if (seatChoice == 2) {
            seatType = "Sleeper";
            fare = 500;
        } else {
            seatType = "AC";
            fare = 1200;
        }

        int numberOfPassengers;
        do {
            numberOfPassengers = readInt("Enter number of passengers: ");

            if (numberOfPassengers <= 0) {
                System.out.println("Enter at least one passenger.");
            } else if (numberOfPassengers > selectedTrain.availableSeats) {
                System.out.println("Only " + selectedTrain.availableSeats + " seats are available.");
            }
        } while (numberOfPassengers <= 0
                || numberOfPassengers > selectedTrain.availableSeats);

        List<Passenger> passengers = new ArrayList<>();

        for (int i = 1; i <= numberOfPassengers; i++) {
            System.out.println("\nPassenger " + i + " details:");

            String name = readString("Name: ");

            int age;
            do {
                age = readInt("Age: ");
                if (age < 0) {
                    System.out.println("Age cannot be negative.");
                }
            } while (age < 0);

            String gender = readString("Gender: ");
            passengers.add(new Passenger(name, age, gender));
        }

        // One PNR is generated for the complete booking.
        String pnrNumber = String.valueOf(pnrCounter++);
        System.out.println("\nBooking successful. Your PNR Number is: " + pnrNumber);

        for (Passenger passenger : passengers) {
            selectedTrain.bookSeat();

            String ticketId = "T" + ticketCounter++;
            Ticket ticket = new Ticket(
                    ticketId,
                    pnrNumber,
                    bookerName,
                    passenger,
                    selectedTrain,
                    journeyDate,
                    seatType,
                    fare
            );

            bookedTickets.put(ticketId, ticket);
            ticket.displayTicket();
        }

        System.out.println("Total Passengers: " + numberOfPassengers);
        System.out.println("Total Fare: Rs. " + (fare * numberOfPassengers));
        System.out.println("Seats Left: " + selectedTrain.availableSeats);
    }

    static LocalDate getJourneyDate() {
        LocalDate today = LocalDate.now();
        LocalDate lastDate = today.plusDays(10);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        System.out.println("\nBooking dates allowed: "
                + today.format(formatter) + " to " + lastDate.format(formatter));

        while (true) {
            String input = readString("Enter journey date (dd-MM-yyyy): ");

            try {
                LocalDate selectedDate = LocalDate.parse(input, formatter);

                if (!selectedDate.isBefore(today) && !selectedDate.isAfter(lastDate)) {
                    return selectedDate;
                }

                System.out.println("Please select a date within the next 10 days.");
            } catch (Exception e) {
                System.out.println("Invalid date. Use dd-MM-yyyy format.");
            }
        }
    }

    static void cancelTicket() {
        System.out.println("\n--- CANCEL TICKET ---");

        if (bookedTickets.isEmpty()) {
            System.out.println("No booked tickets available.");
            return;
        }

        String ticketId = readString("Enter Ticket ID to cancel: ").toUpperCase();
        Ticket ticket = bookedTickets.get(ticketId);

        if (ticket == null) {
            System.out.println("Ticket ID not found.");
            return;
        }

        ticket.train.cancelSeat();
        bookedTickets.remove(ticketId);

        System.out.println("Ticket " + ticketId + " cancelled successfully.");
        System.out.println("PNR: " + ticket.pnrNumber);
        System.out.println("Refund Amount: Rs. " + ticket.fare);
    }

    static void viewAllBookedTickets() {
        System.out.println("\n--- ALL BOOKED TICKETS ---");

        if (bookedTickets.isEmpty()) {
            System.out.println("No tickets have been booked.");
            return;
        }

        for (Ticket ticket : bookedTickets.values()) {
            ticket.displayTicket();
        }
    }

    static String readString(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }

    static int readInt(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}