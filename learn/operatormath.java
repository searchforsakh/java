package learn;

public class operatormath {
    public static void main(String[] args) {
        int a = 100;
        int b = 10;
        System.out.println(a+b);
        System.out.println(a-b);
        System.out.println(a*b);
        System.out.println(a/b);
        System.out.println(a%b);
        System.out.println();

        int c = 100;
        c+=10;
        System.out.println(c);
        c-=10;
        System.out.println(c);
        c*=10;
        System.out.println(c);
        System.out.println();
        
        int d = 100;
        d++;
        System.out.println(d);
        d--;
        System.out.println(d);
        System.out.println();
        
        // operasi perbandingan
        int ab = 100; 
        int cd = 100;
        System.out.println(ab>cd);
        System.out.println(ab<cd);
        System.out.println(ab>=cd);
        System.out.println(ab<=cd);
        System.out.println(ab==cd);
        System.out.println(ab!=cd);
        System.out.println();

        // operasi boolean
        // && = akan true jika 2 nilai bernilai true
        // || = akan false jika 2 nilai bernilai false  
        // ! = kebalikan dari true/false
        var noAbsen = 75;
        var nilai = 100;
        
        boolean lulusAbsen = noAbsen >= 75;
        boolean lulusNilai = nilai >= 75;

        var lulus = lulusAbsen && lulusNilai; 
        System.out.println(lulus);
    }
}
