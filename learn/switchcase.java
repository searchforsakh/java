package learn;

public class switchcase {
    public static void main(String[] args) {
        var nilai= "C";
        switch (nilai) {
            case "A":
                System.out.println("anda lulus dengan baik");
                break;
            case "B":
                System.out.println("anda lulus cukup baik");
                break;
            default:
                System.out.println("anda remedial");
                break;
        }

        // switch lamda
        switch(nilai){
            case "A" -> System.out.println("anda lulus dengan baik");
            case "B","C" -> System.out.println("anda lulus cukup baik");
            case "D" -> System.out.println("anda tidak lulus");
            default -> {
                System.out.println("anda remedial");
            }
        }
        
        // switch tanpa yield(return value)
        String ucapan;
        switch(nilai){
            case "A" -> ucapan = "anda lulus dengan baik";
            case "B" -> ucapan = "anda lulus cukup baik";
            case "C" -> ucapan = "anda tidak lulus";
            default -> {
                ucapan = "anda remedial";
            }
        }
        System.out.println(ucapan);

        // switch yield(return value)
        ucapan = switch(nilai){
            case "A":
                yield "anda lulus dengan baik";
            case "B":
                yield "anda lulus cukup baik";
            case "C":
                yield "anda tidak lulus";
            default :
                yield "anda remedial";
        };
        System.out.println(ucapan);
        
    }
}
