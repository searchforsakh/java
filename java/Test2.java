import java.util.Scanner;
public class Test2{
    public static void main(String[] args){
        // Scanner scanner = new Scanner(System.in);
        // System.out.print("masukkan alas = ");
        // double alas = scanner.nextDouble();
        // System.out.print("masukkan tinggi = ");
        // double tinggi = scanner.nextDouble();
        // double luassegitiga = 1.0/2*alas*tinggi;
        // System.out.println("Luas Segitiga = "+luassegitiga);
        // scanner.close();

        Scanner scanner = new Scanner(System.in);
        System.out.print("Masukkan alas");
        double alas = scanner.nextDouble();
        System.out.print("Masukkan tinggi");
        double tinggi = scanner.nextDouble();
        double luassegitiga = 1.0/2*alas*tinggi;
        System.out.println("Luas Segitiga = " + luassegitiga);
        scanner.close();
    }
}










