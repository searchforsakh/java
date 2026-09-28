package learn;

public class ifstatement {
    public static void main(String[] args) {
        var nilai =70;
        var absen = 90;
        if(nilai >= 75 && absen >= 75){
            System.out.println("anda lulus"); 
        } else {
            System.out.println("anda tidak lulus"); 
        }

        // else if 
        if (nilai >= 90){
            System.out.println("A");
        } else if(nilai >= 80){
            System.out.println("B");
        } else if(nilai >= 70){
            System.out.println("C");
        } else {
            System.out.println("D");
        }

        // ternary operator
        String ucapan = nilai >= 75 ? "anda lulus" : "coba lagi";
        System.out.println(ucapan);
    }

}
