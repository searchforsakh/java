import java.util.Scanner;
public class Testttt {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Masukkan sisi = ");
        double sisi = scanner.nextDouble();
        double luas = sisi * sisi;
        System.out.print("Luas Persegi adalah = "+luas);
        scanner.close();



    }
}
