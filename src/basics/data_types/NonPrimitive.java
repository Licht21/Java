package basics.data_types;

public class NonPrimitive {
    public static void main(String[] args) {
//        ini merupakan tipe data primitive
        int age = 30;

//        ini merupakan tipe data non-primitive dimana tipe nya menjadi sebuah object dan memiliki fungsi
        Integer ageObject = 30;

        int ageAgain = ageObject;

//        Dapat dilihat bahwa ageObject yang merupakan non-primitive memiliki fungsi yang dapat digunakan
        short shortAge = ageObject.shortValue();
    }
}
