import java.util.Scanner;

public class CellPhoneApplication {
    public static void main(String[] args) {

Scanner scanner = new Scanner(System.in);

CellPhone phone = new CellPhone();

        System.out.print("Serial number: ");
        phone.setSerialNumber(Integer.parseInt(scanner.nextLine()));

        System.out.print("Phone model: ");
        phone.setModel(scanner.nextLine());

        System.out.print("Carrier: ");
        phone.setCarrier(scanner.nextLine());

        System.out.print("Phone Number: ");
        phone.setPhoneNumber(scanner.nextLine());

        System.out.print("Owner: ");
        phone.setOwner(scanner.nextLine());

        System.out.println("\n--- Your Info, friend. ---");
        System.out.println("Serial Number: " + phone.getSerialNumber());
        System.out.println("Model: " + phone.getModel());
        System.out.println("Carrier: " + phone.getCarrier());


//      System.out.println("Owner: " + phone.getOwner());




    }
}
