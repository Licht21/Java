package generic;

public class Covariant {
    public static void main(String[] args) {
        DataGeneric<String> dataGeneric = new DataGeneric<>("Aulia");

        dataGeneric.setData("Muhammad");

        System.out.println(dataGeneric.getData());
    }

    public static void process(DataGeneric<? extends Object> data) {
        Object object = data.getData();
//        Error
//        data.setData("oya");
    }
}
