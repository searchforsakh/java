public class Hewan {
   public void suara(){
        System.out.println("Suara hewan");
   }
}

class Kucing extends Hewan{
    @Override
    public void suara() {
       System.out.println("Meong meong");
    }
}

class Anjing extends Hewan {
    @Override
    public void suara(){
        System.out.println("Guk guk");
    }
}
