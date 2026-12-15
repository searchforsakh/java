import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("1. Kucing");
        System.out.println("2. Anjing");
        System.out.print("Masukkan pilihan : ");

        try {
            int pilihan = input.nextInt();
            Hewan h = null;
            String nama = "";

            if(pilihan == 1){
                h = new Kucing();
                nama = "Kucing";
            }else if(pilihan == 2){
                h = new Anjing();
                nama = "Anjing";
            }

            if(h != null){
                System.out.println("Hewan yang dipilih : " + nama);
                System.out.print("Suara hewan : ");
                h.suara();
            } else {
                System.out.println("Pilihan hewan tidak tersedia.");
            }
        } catch(InputMismatchException e) {
            System.out.println("Terjadi kesalahan!");
            System.out.println("Input harus berupa angka.");
        }

        input.close();
    }
}
