package basics.control_flow;

public class While {
    public static void main(String[] args) {
        int nilai = 0;
        while (nilai < 10){
            System.out.println(nilai);
            nilai++;
        }

        do {
            System.out.println(nilai);
            nilai++;
        } while (nilai < 20);
    }
}
