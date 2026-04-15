import java.util.Scanner;

public class CellPhoneApplication {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        CellPhone phone1 = new CellPhone();

        System.out.print("Serial number: ");
        phone1.setSerialNumber(Integer.parseInt(scanner.nextLine()));

        System.out.print("Phone model: ");
        phone1.setModel(scanner.nextLine());

        System.out.print("Carrier: ");
        phone1.setCarrier(scanner.nextLine());

        System.out.print("Phone Number: ");
        phone1.setPhoneNumber(scanner.nextLine());

        System.out.print("Owner: ");
        phone1.setOwner(scanner.nextLine());

        CellPhone phone2 = new CellPhone();

        System.out.print("Serial number: ");
        phone2.setSerialNumber(Integer.parseInt(scanner.nextLine()));

        System.out.print("Phone model: ");
        phone2.setModel(scanner.nextLine());

        System.out.print("Carrier: ");
        phone2.setCarrier(scanner.nextLine());

        System.out.print("Phone Number: ");
        phone2.setPhoneNumber(scanner.nextLine());

        System.out.print("Owner: ");
        phone2.setOwner(scanner.nextLine());

    }
        System.out.println("\n--- Your Info, friend. ---");
        System.out.println("Serial Number: " + phone.getSerialNumber());
        System.out.println("Model: " + phone.getModel());
        System.out.println("Carrier: " + phone.getCarrier());


//      System.out.println("Owner: " + phone.getOwner());




    }
}
