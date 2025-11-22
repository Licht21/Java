package generic;

public class DataApp {
    public static void main(String[] args) {
//        DataNoGeneric dataNoGeneric = new DataNoGeneric();
//        dataNoGeneric.setData(123);
//        String name = (String) dataNoGeneric.getData();
//
//        System.out.println(name);

        DataGeneric<String> dataGeneric = new DataGeneric<>("Muhammad");
        dataGeneric.setData("Muhammad");
        System.out.println(dataGeneric.getData());

//        Multiple Parameter Generic
        Pair<String, String> pair = new Pair<>("Muhammad","Yusuf");
        String[] names = {
                "Muhammad",
                "Yusuf",
                "Aulia"
        };
        int length = pair.arrayLength(names);
        System.out.println(length);
    }
}
