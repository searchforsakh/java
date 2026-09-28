package learn;

public class scope {
    public static void main(String[] args) {
        
    }
    static void sayHello(String name){
        String hello = "hello" + name;
        if (!name.isBlank()){
            String hi = "hi"+name;
            System.out.println(hi); 
        }
        // System.out.println(hi); error
        System.out.println(hello);
    }
}

/**
 * ini komentar
 * sndknas
 * sdasda
 * addasd
 */
