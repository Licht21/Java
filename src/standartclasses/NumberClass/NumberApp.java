package standartclasses.NumberClass;

public class NumberApp {
    public static void main(String[] args) {
       Integer num = 10;
       String nums = "20";

       double doubleConversion = num.doubleValue();
       float floatConversion = num.floatValue();

       int integerConversion = Integer.parseInt(nums);

        System.out.println(doubleConversion);
        System.out.println(floatConversion);
        System.out.println(integerConversion);
    }
}
