public class Kendaraan {
    String jenisKendaraan;
    int tarifPerJam;

    public Kendaraan(String jenisKendaraan, int tarifPerJam){
        this.jenisKendaraan = jenisKendaraan;
        this.tarifPerJam = tarifPerJam;
    }

    public int hitungBiaya(int jam) {
        return tarifPerJam * jam;
    }
}

class Motor extends Kendaraan{
    public Motor() {
        super("Motor", 2000);
    }

    @Override
    public int hitungBiaya(int jam){
       return 2000 * jam;
    }
}

class Mobil extends Kendaraan {
    public Mobil(){
        super("Mobil", 5000);
    }

    @Override
    public int hitungBiaya(int jam) {
        return 5000 * jam;
    }
}

class Bus extends Kendaraan{
    public Bus() {
       super("Bus", 10000);
    }

    @Override
    public int hitungBiaya(int jam){
        return 10000 * jam;
    }
}
