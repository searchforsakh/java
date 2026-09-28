package learn;

public class loop {
    public static void main(String[] args) {
        // for
        for(var counter = 1; counter <=10; counter++ ){
            System.out.println("Perulangan"+counter);
        }
        // while
        var counter1 =1;
        while (counter1 <=10){
            System.out.println("perulangan"+counter1);
            counter1++;
        }
        // do while
        var counter = 11; // untuk case menampilkan printout 1 kali pada saat kondisi awal false
        do{
            System.out.println("perulangan ke " + counter);
            counter++;
        } while(counter <= 10);
        
        // break
        while(true){
            System.out.println("Perulangan - "+counter );
            counter++;
            if(counter > 19){
                break;
            }
        }

        // continue
        for (int angka = 1; angka <=10; angka++){
            if(angka == 5){ // menskip angka yang diinginkan
                continue;
            }
            System.out.println(angka);
        }

        // foreach untuk looping array
        String[] names = {
            "sakha", "pratama", "aulia", "rico"
        };
        for (var value : names){ // menyimpan variable value yang diambil dari value array(isi array)
            System.out.println(value);
        }
    }
}
