import java.util.Scanner;
public class Test{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Masukkan Sisi = ");
        int sisi = scanner.nextInt();
        int luas = sisi*sisi;
        System.out.print("Luas sisi = "+luas);
        scanner.close();
    }
}