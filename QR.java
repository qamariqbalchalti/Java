import java.io.*;
import java.util.*;

public class QR {
    static Scanner sc = new Scanner(System.in);
    static final String PACKAGE_FILE = "QR tours.txt";

    public static void main(String[] args) {
        System.out.println("==============================================================");
        System.out.println("|                QAMAR & REHMAT TOUR COMPANY                 |");
        System.out.println("|                     >>> Q & R TOURS <<<                    |");
        System.out.println("|                                                            |");
        System.out.println("|   Welcome to the world of adventure, comfort, and memories!|");
        System.out.println("|   Discover breathtaking destinations with our expert team. |");
        System.out.println("|                                                            |");
        System.out.println("|            Join us today and start your journey!           |");
        System.out.println("==============================================================");

        while (true) {
            try {
                System.out.println("=================================================");
                System.out.println("|             Q@R TOURS MAIN MENU               |");
                System.out.println("|-----------------------------------------------|");
                System.out.println("|  1. Admin Login                               |");
                System.out.println("|  2. Customer Login                            |");
                System.out.println("|  3. Exit                                      |");
                System.out.println("=================================================");
                System.out.print("Select option: ");

                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        adminLogin();
                        break;
                    case 2:
                        customerPortal();
                        break;
                    case 3:
                        System.out.println("Thank you for using QR Tours!");
                        return;
                    default:
                        System.out.println("Invalid option.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                sc.nextLine(); // clear buffer
            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
            }
        }
    }

    public static void adminLogin() {
        try {
            System.out.print("Enter admin email: ");
            String email = sc.nextLine();
            System.out.print("Enter admin password: ");
            String password = sc.nextLine();

            boolean isVerified = false;
            FileReader fr = new FileReader("login.txt");
            BufferedReader br = new BufferedReader(fr);
            String line = br.readLine();
            while (line != null) {
                String[] data = line.split(",");
                if (data.length >= 2) {
                    String userEmail = data[0];
                    String userPassword = data[1];
                    if (email.equalsIgnoreCase(userEmail) && password.equals(userPassword)) {
                        isVerified = true;
                        break;
                    }
                }
                line = br.readLine();
            }
            br.close();

            if (isVerified) {
                System.out.println("Admin logged in successfully.");
                adminMenu();
            } else {
                System.out.println("Invalid credentials.");
            }
        } catch (FileNotFoundException e) {
            System.out.println("Login file not found.");
        } catch (IOException e) {
            System.out.println("Error reading login file.");
        } catch (Exception e) {
            System.out.println("An unexpected error occurred during admin login.");
        }
    }

    public static void adminMenu() {
        while (true) {
            try {
                System.out.println("==============================================================");
                System.out.println("|                        ADMIN MENU                          |");
                System.out.println("|------------------------------------------------------------|");
                System.out.println("|  1. Add Tour Package                                       |");
                System.out.println("|  2. View Tour Packages                                     |");
                System.out.println("|  3. Delete Tour Package                                    |");
                System.out.println("|  4. Check the Booking Information                          |");
                System.out.println("|  5. Logout                                                 |");
                System.out.println("==============================================================");
                System.out.print("Choose option: ");

                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        addPackage();
                        break;
                    case 2:
                        viewPackages();
                        break;
                    case 3:
                        deletePackage();
                        break;
                    case 4:
                        checkBookings();
                        break;
                    case 5:
                        System.out.println("Admin logged out.");
                        return;
                    default:
                        System.out.println("Invalid option.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid number.");
                sc.nextLine();
            } catch (Exception e) {
                System.out.println("Unexpected error in admin menu: " + e.getMessage());
            }
        }
    }

    public static void addPackage() {
        try {
            FileWriter fw = new FileWriter(PACKAGE_FILE, true);
            BufferedWriter bw = new BufferedWriter(fw);

            System.out.print("Enter package name: ");
            String name = sc.nextLine();
            System.out.print("Enter destination (abcc-ssss-ssss-sss): ");
            String destination = sc.nextLine();
            System.out.print("Enter base price: ");
            int price = sc.nextInt();
            System.out.print("Enter group capacity: ");
            int capacity = sc.nextInt();
            sc.nextLine();

            bw.write(name + "," + destination + "," + price + "," + capacity);
            bw.newLine();
            bw.close();
            System.out.println("Package added successfully.");
        } catch (IOException e) {
            System.out.println("Error saving package: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Invalid number input. Package not added.");
            sc.nextLine();
        }
    }

    public static void viewPackages() {
        System.out.println("\n    AVAILABLE PACKAGES    ");
        try {
            FileReader fr = new FileReader(PACKAGE_FILE);
            BufferedReader br = new BufferedReader(fr);
            String line = br.readLine();
            int count = 1;
            while (line != null) {
                String[] data = line.split(",");
                if (data.length >= 4) {
                    System.out.println(count++ + ". " + data[0] + " || " + data[1] + " || Price: " + data[2] + " || Group Capacity: " + data[3]);
                }
                line = br.readLine();
            }
            br.close();
        } catch (FileNotFoundException e) {
            System.out.println("Package file not found.");
        } catch (IOException e) {
            System.out.println("Error reading package file.");
        }
    }

    public static void deletePackage() {
        List<String> packages = new ArrayList<>();
        try {
            FileReader fr = new FileReader(PACKAGE_FILE);
            BufferedReader br = new BufferedReader(fr);
            String line = br.readLine();
            while (line != null) {
                packages.add(line);
                line = br.readLine();
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Error reading packages.");
            return;
        }

        if (packages.isEmpty()) {
            System.out.println("No packages to delete.");
            return;
        }

        System.out.println("\n    PACKAGES IN THE LIST    ");
        for (int i = 0; i < packages.size(); i++) {
            try {
                String[] data = packages.get(i).split(",");
                System.out.println((i + 1) + ". " + data[0] + " | " + data[1] + " | Price: " + data[2]);
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Corrupted package data at index " + (i + 1));
            }
        }

        try {
            System.out.print("Enter package number to delete: ");
            int delIndex = sc.nextInt();
            sc.nextLine();

            if (delIndex < 1 || delIndex > packages.size()) {
                System.out.println("Invalid index.");
                return;
            }

            packages.remove(delIndex - 1);

            FileWriter fw = new FileWriter(PACKAGE_FILE);
            BufferedWriter bw = new BufferedWriter(fw);
            for (String pkg : packages) {
                bw.write(pkg);
                bw.newLine();
            }
            bw.close();
            System.out.println("Package deleted successfully.");
        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter a number.");
            sc.nextLine();
        } catch (IOException e) {
            System.out.println("Error updating package file.");
        }
    }

    public static void checkBookings() {
        System.out.println("\n--- Booking Information ---");
        try {
            FileReader fr = new FileReader("CustomerInfo.txt");
            BufferedReader br = new BufferedReader(fr);
            String line = br.readLine();
            while (line != null) {
                if (!line.trim().isEmpty()) {
                    System.out.println(line);
                    System.out.println(br.readLine());
                    System.out.println(br.readLine());
                    System.out.println();
                }
                line = br.readLine();
            }
            br.close();
        } catch (FileNotFoundException e) {
            System.out.println("Customer bookings not found.");
        } catch (IOException e) {
            System.out.println("Error reading bookings.");
        }
    }

    public static void customerPortal() {
        try {
            System.out.print("Enter your name: ");
            String name = sc.nextLine();

            System.out.println("\nWelcome " + name + "!");
            viewPackages();

            System.out.print("\nSelect package number to book: ");
            int pkgNum = sc.nextInt();
            sc.nextLine();

            String[] selectedPackage = getPackageByIndex(pkgNum);
            if (selectedPackage == null || selectedPackage.length < 4) {
                System.out.println("Invalid package selected.");
                return;
            }

            System.out.println("===============================================");
            System.out.println("|               SELECT VEHICLE                |");
            System.out.println("|---------------------------------------------|");
            System.out.println("|  1. Parado TZ        (+3000)                |");
            System.out.println("|  2. Civic            (+1000)                |");
            System.out.println("|  3. jeep              (+2000)               |");
            System.out.println("|  4. GLi              (+0)                   |");
            System.out.println("===============================================");
            System.out.print("Choose vehicle: ");

            int vehicle;
            try {
                vehicle = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Defaulting to GLi.");
                vehicle = 4;
            }

            int rent;
            switch (vehicle) {
                case 1: rent = 3000; break;
                case 2: rent = 1000; break;
                case 3: rent = 2000; break;
                case 4: rent = 0; break;
                default:
                    System.out.println("Invalid vehicle. Defaulting to GLi.");
                    rent = 0;
            }

            int basePrice = Integer.parseInt(selectedPackage[2]);
            int total = basePrice + rent;
            System.out.println("Total amount: " + total);

            // Contact number input with consist of 11 digits
            String contact;
            while (true) {
                System.out.print("Enter your contact number (11 digits): ");
            contact = sc.nextLine();
            if (contact.matches("\\d{11}")) {
                break;
            } else {
                System.out.println("Invalid contact number. It must be exactly 11 digits.");
            }
        }

            // Credit card number input consist of 13 digits
        String card;
        while (true) {
            System.out.print("Enter your credit card number (13 digits): ");
        card = sc.nextLine();
        if (card.matches("\\d{13}")) {
            break;
        } else {
            System.out.println("Invalid credit card number. It must be exactly 13 digits.");
            }
        }


            System.out.println("\nProcessing payment to QIC Bank (Acc #: 1122334455)...");
            System.out.println("Payment of " + total + " successful!");
            System.out.println("Booking confirmed for " + selectedPackage[0] + " to " + selectedPackage[1]);
            System.out.println("Thank you, " + name + "! We will contact you at " + contact);

            try {
                int bookingNumber = (int) (Math.random() * 90000) + 10000;

                FileWriter fw = new FileWriter("CustomerInfo.txt", true);
                BufferedWriter bw = new BufferedWriter(fw);
                bw.write("Booking Number: " + bookingNumber);
                bw.newLine();
                bw.write("Booking confirmed for " + selectedPackage[0] + " to " + selectedPackage[1]);
                bw.newLine();
                bw.write("Customer Name: " + name + ", Contact: " + contact);
                bw.newLine();
                bw.write("Credit Card: " + card);
                bw.newLine();
                bw.newLine();
                bw.close();
            } catch (IOException e) {
                System.out.println("Problem writing booking to file.");
            }

        } catch (Exception e) {
            System.out.println("An error occurred during booking: " + e.getMessage());
        }
    }

    public static String[] getPackageByIndex(int index) {
        try {
            FileReader fr = new FileReader(PACKAGE_FILE);
            BufferedReader br = new BufferedReader(fr);
            String line = br.readLine();
            int count = 1;
            while (line != null) {
                if (count == index) {
                    br.close();
                    return line.split(",");
                }
                count++;
                line = br.readLine();
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Error reading packages.");
        }
        return null;
    }
}
