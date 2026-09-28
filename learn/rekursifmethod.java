package learn;

public class rekursifmethod { // memanggil parametr didalam method
    public static void main(String[] args) {
        System.out.println(factiorial(5));
        System.out.println(faktorialrekursif(5));
    }
    static int factiorial(int value){
        var result = 1;
        for(var counter = 1; counter <= value; counter++){
            result = counter*result;
            // result *= counter;
        }
        return result;
    }
    static int faktorialrekursif(int value){
        if(value == 1){
            return 1;
        } else{
            return value*faktorialrekursif(value-1);
        }
    }
}
