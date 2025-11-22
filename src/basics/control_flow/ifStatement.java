package basics.control_flow;

public class ifStatement {
    public static void main(String[] args) {
//        if statement merupakan salah satu control flow yang berguna jika ada satu atau lebih kondisi
        int nilai = 90;

        if(nilai > 89) {
            System.out.println("A");
        } else if (nilai > 69) {
            System.out.println("B");
        } else {
            System.out.println("coba lagi");
        }
    }
}
