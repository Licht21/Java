package basics.control_flow;

public class SwitchStatement {
    public static void main(String[] args) {
//        berbeda dengan if, switch digunakan untuk kondisi yang lebih sederhana
        String nilai = "A";

        switch (nilai) {
            case "A":
                System.out.println("wow");
                break;
            case "B":
                System.out.println("Cukup");
                break;
            default:
                System.out.println("OK");
        }

//        Di java, ada switch lambda dimana kita tidak perlu lagi menggunakan break secara eksplisit
        switch (nilai) {
            case "A" -> System.out.println("Wow");
            default -> System.out.println("Ok");
        }

//        di switch juga ada yield, dimana yield digunakan ketika kita ingin sebuah swicth statement mengembalikan
//        sebuah nilai ke sebuah variable
        String ucapan;
        ucapan = switch (nilai) {
            case "A":
                yield "Wow";
            default:
                yield "Ok";
        };

        System.out.println(ucapan);
    }
}
