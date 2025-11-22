package basics.data_types;

public class NumberConversion {
    public static void main(String[] args) {
//        Widening casting berarti mengganti tipe data number menjadi tipe data yang lebih besar ukurannya
//        Sehingga tidak perlu casting manual
        int iniInt = 10;
        long iniLong = iniInt;

//        Sedangkan narowwing casting berarti mengganti tipe data number menjadi tipe data yang ukurannya lebih kecil
//        Sehingga perlu tambahan casting
        long narrowLong = 1000000000;
        int narrowInt = (int) narrowLong;

        System.out.println(iniLong);
        System.out.println(narrowInt);
    }
}
