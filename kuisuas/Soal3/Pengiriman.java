public abstract class Pengiriman {
    String namaLayanan;
    int tarif;
    int tambahan;

    Pengiriman(String namaLayanan, int tarif, int tambahan) {
        this.namaLayanan = namaLayanan;
        this.tarif = tarif;
        this.tambahan = tambahan;
    }

    int hitungBiaya(int berat) throws Exception {
        if (berat < 1) {
            throw new Exception("Berat barang minimal 1 kg.");
        }
        if (berat > 50) {
            throw new Exception("Berat barang tidak boleh lebih dari 50 kg.");
        }
        int total = berat * tarif + tambahan;
        return total;
    }
}

class Reguler extends Pengiriman {
    Reguler() {
        super("Reguler", 10000, 0);
    }
}

class Express extends Pengiriman {
    Express() {
        super("Express", 20000, 5000);
    }
}

class ExpressPremium extends Express {
    ExpressPremium() {
        namaLayanan = "Express Premium";
        tambahan = tambahan + 10000;
    }
}