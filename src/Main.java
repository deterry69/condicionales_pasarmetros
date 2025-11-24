import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce los metros: ");
        double metros = sc.nextDouble();

        System.out.println("Introduce la unidad de destino (km, cm, mm): ");
        String unidad = sc.next();

        if (unidad.equalsIgnoreCase("km")) {
            System.out.println(metros / 1000 + " km");
        }
        else if (unidad.equalsIgnoreCase("cm")) {
            System.out.println(metros * 100 + " cm");
        }
        else if (unidad.equalsIgnoreCase("mm")) {
            System.out.println(metros * 1000 + " mm");
        }
    }
}