public class Week1 {
    public static void main(String[] args) {
        // 1. Menghitung Luas Segitiga (Rumus: 0.5 * alas * tinggi)
        double alas = 10.0;
        double tinggi = 5.0;
        double luasSegitiga = 0.5 * alas * tinggi;
        System.out.println("Luas Segitiga : " + luasSegitiga);

        // 2. Menghitung Luas Persegi Panjang (Rumus: panjang * lebar)
        double panjang = 8.0;
        double lebar = 4.0;
        double luasPersegiPanjang = panjang * lebar;
        System.out.println("Luas Persegi Panjang : " + luasPersegiPanjang);

        // 3. Menghitung Keliling Lingkaran (Rumus: 2 * PI * r)
        double jariJari = 7.0;
        double kelilingLingkaran = 2 * Math.PI * jariJari;
        System.out.println("Keliling Lingkaran : " + kelilingLingkaran);
    }
}
