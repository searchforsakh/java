import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean ulang = true;

        while(ulang) {
            System.out.println("1. Motor");
            System.out.println("2. Mobil");
            System.out.println("3. Bus");
            System.out.print("Pilih jenis kendaraan : ");

            try {
                int pil = sc.nextInt();
                Kendaraan k;

                if(pil == 1){
                    k = new Motor();
                } else if(pil == 2){
                    k = new Mobil();
                } else if(pil == 3){
                    k = new Bus();
                } else {
                    throw new IllegalArgumentException("Pilihan tidak tersedia.");
                }

                System.out.print("Masukkan lama parkir : ");
                int jam = sc.nextInt();

                if(jam <= 0){
                    throw new IllegalArgumentException("Lama parkir harus lebih dari 0.");
                }

                int total = k.hitungBiaya(jam);

                System.out.println("===== STRUK PARKIR =====");
                System.out.println("Jenis kendaraan : " + k.jenisKendaraan);
                System.out.println("Tarif per jam : Rp" + k.tarifPerJam);
                System.out.println("Lama parkir : " + jam + " jam");
                System.out.println("Total biaya : Rp" + total);

                ulang = false;
            } catch(InputMismatchException e) {
                System.out.println("Input harus berupa angka.");
                sc.nextLine();
            } catch(IllegalArgumentException e) {
                System.out.println(e.getMessage());
            } finally {
                System.out.println("Proses pengecekan parkir selesai.");
            }

            if(ulang) {
                System.out.println("Silakan masukkan kembali data.");
            }
        }

        sc.close();
    }
}
