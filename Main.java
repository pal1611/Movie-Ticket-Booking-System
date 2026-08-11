import java.util.*;
// Abstract class for Payment (Abstraction)
abstract class Payment 
{
    double amount;

    Payment(double amount) 
    {
        this.amount = amount;
    }

    abstract void pay(); // implemented differently in subclasses
}

// Different payment types (Polymorphism)
class UpiPayment extends Payment 
{
    UpiPayment(double amount) 
    { super(amount); }
    void pay() 
    { 
        System.out.println("Paid Rs." + amount + " using UPI."); 
    }
}

class CardPayment extends Payment {
    CardPayment(double amount) { super(amount); }
    void pay() { System.out.println("Paid Rs." + amount + " using Card."); }
}

class CashPayment extends Payment {
    CashPayment(double amount) { super(amount); }
    void pay() { System.out.println("Paid Rs." + amount + " in Cash."); }
}

// Movie class (Encapsulation)
class Movie {
    private String title;
    private char[][] seats; // 10x10 seat matrix (A–J rows, 1–10 columns)

    public Movie(String title) {
        this.title = title;
        seats = new char[10][10];
        initializeSeats();
    }

    private void initializeSeats() {
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                seats[i][j] = (char) ('1' + j);
            }
        }
    }

    public String getTitle() { return title; }

    public void displaySeats() 
    {
        System.out.println("\n-------- Seating Layout for " + title + " --------");
        for (int i = 0; i < 10; i++) {
            System.out.print((char) ('A' + i) + " ");
            for (int j = 0; j < 10; j++) {
                System.out.print((seats[i][j] == '*'
                        ? " *"
                        : " " + (j + 1)));
            }
            System.out.println();
        }
    }

    public boolean bookSpecificSeats(List<String> selectedSeats) {
        for (String s : selectedSeats) {
            int row = s.toUpperCase().charAt(0) - 'A';
            int col = Integer.parseInt(s.substring(1)) - 1;

            if (row < 0 || row >= 10 || col < 0 || col >= 10 || seats[row][col] == '*') {
                System.out.println("Seat " + s + " is invalid or already booked!");
                return false;
            }
        }
        for (String s : selectedSeats) {
            int row = s.toUpperCase().charAt(0) - 'A';
            int col = Integer.parseInt(s.substring(1)) - 1;
            seats[row][col] = '*';
        }
        return true;
    }
}

// User class
class User {
    private String username;
    private String password;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public boolean login(String uname, String pass) {
        return this.username.equals(uname) && this.password.equals(pass);
    }

    public String getUsername() { return username; }
}

// Admin class extending User (Inheritance)
class Admin extends User {
    private List<Movie> movies;

    public Admin(String username, String password, List<Movie> movies) {
        super(username, password);
        this.movies = movies;
    }

    public void addMovie(String title) {
        movies.add(new Movie(title));
        System.out.println("Movie '" + title + "' added successfully with 100 seats.");
    }

    public void viewMovies() {
        System.out.println("\n----------- Movie List -----------");
        if (movies.isEmpty()) {
            System.out.println("No movies available yet.");
        } else {
            for (Movie m : movies) {
                System.out.println("- " + m.getTitle());
            }
        }
    }
}

// Ticket class
class Ticket {
    private Movie movie;
    private List<String> seatsBooked;
    private double totalAmount;

    public Ticket(Movie movie, List<String> seatsBooked, double totalAmount) {
        this.movie = movie;
        this.seatsBooked = seatsBooked;
        this.totalAmount = totalAmount;
    }

    public void printTicket() {
        System.out.println("\n----------- Ticket -----------");
        System.out.println("Movie: " + movie.getTitle());
        System.out.println("Seats: " + seatsBooked);
        System.out.println("Total: Rs." + totalAmount);
        System.out.println("--------------------------------");
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Movie> movies = new ArrayList<>();

        // Multiple users and admins
        List<User> users = new ArrayList<>();
        users.add(new User("user1", "pass123"));
        users.add(new User("user2", "qwerty"));
        users.add(new User("user3", "abc123"));

        List<Admin> admins = new ArrayList<>();
        admins.add(new Admin("admin1", "admin@1", movies));
        admins.add(new Admin("admin2", "admin@2", movies));
        admins.add(new Admin("admin3", "admin@3", movies));

        boolean running = true;

        while (running) {
            System.out.println("\n************ Movie Ticket Booking System ************");
            System.out.print("""
                    Please enter:
                     1 to Login as Admin
                     2 to Login as Registered User
                     3 to Register a New User
                     4 to Exit
                    Your choice: """);
            int choice = sc.nextInt();

            if (choice == 4) {
                System.out.println("Exiting system... \n Thank you!");
                running = false;
                break;
            }

            switch (choice) {
                case 3 -> {
                    // Register a new user
                    System.out.print("Please enter the new username: ");
                    String newUser = sc.next();
                    System.out.print("Please enter the new password: ");
                    String newPass = sc.next();
                    users.add(new User(newUser, newPass));
                    System.out.println("New user registered successfully!");
                }

                case 2 -> {
                    // User login
                    User currentUser = null;
                    for (int attempt = 1; attempt <= 3 && currentUser == null; attempt++) {
                        System.out.print("Enter username: ");
                        String uname = sc.next();
                        System.out.print("Enter password: ");
                        String pass = sc.next();

                        for (User u : users) {
                            if (u.login(uname, pass)) {
                                currentUser = u;
                                break;
                            }
                        }

                        if (currentUser == null) {
                            System.out.println("Invalid credentials. Attempts left: " + (3 - attempt));
                            if (attempt == 3) continue;
                        }
                    }

                    if (currentUser == null) {
                        System.out.println("Login failed! Returning to the main menu.");
                        break;
                    }

                    System.out.println("Welcome, " + currentUser.getUsername() + "!");
                    if (movies.isEmpty()) {
                        System.out.println("No movies available yet. Please try later.");
                        break;
                    }

                    System.out.println("Available Movies:");
                    for (int i = 0; i < movies.size(); i++) {
                        System.out.println((i + 1) + ". " + movies.get(i).getTitle());
                    }

                    System.out.print("\nChoose a movie number: ");
                    int movieChoice = sc.nextInt();
                    Movie selectedMovie = movies.get(movieChoice - 1);

                    selectedMovie.displaySeats();
                    System.out.print("Enter number of seats to book: ");
                    int numSeats = sc.nextInt();
                    sc.nextLine();

                    List<String> selectedSeats = new ArrayList<>();
                    for (int i = 0; i < numSeats; i++) {
                        System.out.print("Enter seat " + (i + 1) + " (e.g., A1): ");
                        selectedSeats.add(sc.next().toUpperCase());
                    }

                    if (selectedMovie.bookSpecificSeats(selectedSeats)) {
                        double total = numSeats * 150.0;

                        System.out.print("Payment method (1-UPI, 2-Card, 3-Cash): ");
                        int payOpt = sc.nextInt();

                        Payment payment;
                        switch (payOpt) {
                            case 1 -> payment = new UpiPayment(total);
                            case 2 -> payment = new CardPayment(total);
                            default -> payment = new CashPayment(total);
                        }

                        payment.pay();
                        Ticket ticket = new Ticket(selectedMovie, selectedSeats, total);
                        ticket.printTicket();
                        System.out.println("Booking successful. Enjoy your movie!");
                    }
                }

                case 1 -> {
                    // Admin login
                    Admin currentAdmin = null;
                    for (int attempt = 1; attempt <= 3 && currentAdmin == null; attempt++) {
                        System.out.print("Enter admin username: ");
                        String uname = sc.next();
                        System.out.print("Enter admin password: ");
                        String pass = sc.next();

                        for (Admin a : admins) {
                            if (a.login(uname, pass)) {
                                currentAdmin = a;
                                break;
                            }
                        }

                        if (currentAdmin == null) {
                            System.out.println("Invalid credentials. Attempts left: " + (3 - attempt));
                        }
                    }

                    if (currentAdmin == null) {
                        System.out.println("Login failed! Returning to main menu.");
                        break;
                    }

                    System.out.println("Admin login successful.\n");
                    currentAdmin.viewMovies();

                    System.out.print("Add a new movie? (y/n): ");
                    char add = sc.next().charAt(0);
                    if (add == 'y' || add == 'Y') {
                        System.out.print("Enter movie title: ");
                        sc.nextLine();
                        String title = sc.nextLine();
                        currentAdmin.addMovie(title);
                    }
                }

                default -> System.out.println("Invalid option!");
            }
        }

        sc.close();
    }
}
