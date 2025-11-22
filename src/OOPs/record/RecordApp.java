package OOPs.record;

public class RecordApp {
    public static void main(String[] args) {
        RecordClass recordApp = new RecordClass("Aulia");

        System.out.println(recordApp.username());
        System.out.println(recordApp.password());
        System.out.println(recordApp.toString());
    }
}
