import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Pengiriman[] layanan = {new Reguler(), new Express(), new ExpressPremium()};
        int jumlah = 0;
        int pendapatan = 0;
        boolean jalan = true;

        while (jalan) {
            System.out.println("1. Reguler");
            System.out.println("2. Express");
            System.out.println("3. Express Premium");
            System.out.println("0. Keluar");
            System.out.print("Pilih layanan : ");

            int pilihan = -1;
            try {
                pilihan = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Pilihan layanan harus berupa bilangan bulat.");
                System.out.println("Transaksi gagal.");
                System.out.println("Proses transaksi selesai.");
                sc.nextLine();
                continue;
            }

            if (pilihan == 0) {
                jalan = false;
                break;
            }

            try {
                Pengiriman paket = layanan[pilihan - 1];
                sc.nextLine();
                System.out.print("Nama pelanggan : ");
                String nama = sc.nextLine();

                int berat = 0;
                int total = 0;
                boolean ok = false;
                while (!ok) {
                    System.out.print("Berat barang : ");
                    try {
                        berat = sc.nextInt();
                        total = paket.hitungBiaya(berat);
                        ok = true;
                    } catch (InputMismatchException e) {
                        System.out.println("Berat barang harus berupa bilangan bulat.");
                        sc.nextLine();
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                }

                System.out.println("===== STRUK PENGIRIMAN =====");
                System.out.println("Nama pelanggan : " + nama);
                System.out.println("Jenis layanan : " + paket.namaLayanan);
                System.out.println("Berat barang : " + berat + " kg");
                System.out.println("Tarif per kg : Rp" + paket.tarif);
                System.out.println("Biaya tambahan : Rp" + paket.tambahan);
                System.out.println("Total biaya : Rp" + total);

                jumlah = jumlah + 1;
                pendapatan = pendapatan + total;
                System.out.println("Transaksi berhasil.");
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Pilihan layanan tidak tersedia.");
                System.out.println("Transaksi gagal.");
            } finally {
                System.out.println("Proses transaksi selesai.");
            }
        }

        System.out.println("Jumlah transaksi berhasil : " + jumlah);
        System.out.println("Total pendapatan : Rp" + pendapatan);
        System.out.println("Terima kasih. Program selesai.");
        sc.close();
    }
}