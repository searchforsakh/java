package learn;

public class method {
    public static void main(String[] args) {
        // method/function
        sayHelloWorld();

        // method parameter
        nama("Sakha", "pratama");
        nama("siti", "aulia");

        // method return value
        // var angka1 = 20;
        // var angka2 = 30;
        // var hasil = jumlah(angka1, angka2);
        // System.out.println(hasil);
        var hasil2 = jumlah(200, 100);
        System.out.println(hasil2);
        System.out.println(jumlah(200, 200));
        System.out.println(hitung(100, "+", 20));

        // method variable argument
        int[] values = {80,80,70,60,100};
        sayCongrats("sakha", values);
        sayCongrats("sakha", 80,80,70,60,100 );

        // method overloading = untuk membuat method dengan nama yang lebih dari sekali dengan data parameter yang berbeda
        sayHello();
        sayHello("Sakha");
        sayHello("Sakha", "parker");
    }
    static void sayHelloWorld(){
        System.out.println("helloworld1");
        System.out.println("helloworld2");
    }
    static void nama(String firstname, String lastname){
        System.out.println(firstname+" "+lastname);
    }
    static int jumlah(int angka1, int angka2){
        var total = angka1+angka2;
        return total; // mengembalikan hasil
    }
    static int hitung(int value1, String operasi, int value2){
        switch(operasi){
            case "+":
                return value1+value2;
            case "-":
                return value1-value2;
            default:
                return 0;
        }
    }
                static void sayCongrats(String name, int... values){
                    var total = 0;
                    for (var value: values){
                        total+=value;
                    }
                    var finalvalue = total/values.length;
                    if (finalvalue >= 75){
                        System.out.println("selamat "+name+" anda lulus");
                    } else {
                        System.out.println("anda belum lulus");
                    }
                }
                static void sayHello(){
                    System.out.println("Hello world");
                }
                static void sayHello(String firstname){
                    System.out.println(firstname + " Pratama");
                }
                static void sayHello(String firstname, String lastname){
                    System.out.println(firstname+" "+lastname);
                }
            }
