package learn;

public class array {
    public static void main(String[] args) {
        String[] arrayStrings = new String[3]; // object creation statement untuk mendeklarasikan tipe data string dan menentukan jumlah indexnya
        arrayStrings[0] = "sakha";
        arrayStrings[1] = "pratama";
        arrayStrings[2] = "daryl"; 
        System.out.println(arrayStrings[0]);
        System.out.println(arrayStrings[1]);
        System.out.println(arrayStrings[2]);
        arrayStrings[2] = "budi"; 
        System.out.println(arrayStrings[2]);
        System.out.println();
        
        //shortcut
        String[] mahasiswa = {
            "budi","ari","bowo"
        };
        System.out.println(mahasiswa[1]);
        mahasiswa[1] = "bambang"; // mengubah value
        mahasiswa[2] = null; // menghapus value dengan mengubah value
        System.out.println(mahasiswa[1]);
        
        int[] nilai = {
            1,2,1,2,3
        };
        System.out.println(nilai[1]);
        
        long[] absen = {
            1,5,3,5,6,2,2,1
        }; // tipe data primitif
        System.out.println(absen[1]);
        Long[] absen1 = {
            1L,5L,3L,5L,7L,2L,2L,1L
        }; // tipe data bukan primitiv / tipe data object, bisa digunakan ketika menggunakan method atau OOP
        System.out.println(absen1[1]);
        System.out.println(absen1.length);
        System.out.println();
        
        // nested array
        String[][] members = {
            {"Sakha", "Pratama"},
            {"Siti", "Aulia"},
            {"Senli"}
        };
        System.out.println(members[1][0]);
    }
}
