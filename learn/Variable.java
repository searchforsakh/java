package learn;

public class Variable {
    public static void main(String[] args) {
        String name; 
        name = "sakha pratama";
        int age;
        age = 20;
        String address = "Jakarta";
        System.out.println(name);
        System.out.println(age);
        System.out.println(address);
        
        name = "budi"; // mengubah nilai variabel name menjadi budi *java program dari atas kebawah
        System.out.println(name);
        
        // var = tipe data yang bisa digunakan untuk membuat variable tanpa menyebutkan tipe datanyas
        var namalengkap = "sakha"; // harus langsung mendeklarasikan isi variablenya
        System.out.println(namalengkap);
        // final = untuk membuat nilai variablenya tidak bisa diubah
        final String nama;
        nama = "sakhhh";
        System.out.println(nama);
        // nama = "sakhi"; // tidak bisa diubah
        // System.out.println(nama);

    }
}
