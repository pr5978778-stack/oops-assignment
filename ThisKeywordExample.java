package oops;
import java.util.Scanner;
class Device {
    private String name;
    private String type;
    Device(String name, String type) {
        this.name = name;
        this.type = type;}
    public void updateName(String name) {
        this.name = name;}
    public void showDetails() {
        System.out.println("Device Name: " + this.name);
        System.out.println("Device Type: " + this.type);
    }
}
public class ThisKeywordExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Device d1 = new Device("Fan", "Electrical");
        System.out.println("Original Device Details:");
        d1.showDetails();
        System.out.print("\nEnter new name for device: ");
        String newName = sc.nextLine();
        d1.updateName(newName);
        System.out.println("\nUpdated Device Details:");
        d1.showDetails();
        sc.close();
    }
}
