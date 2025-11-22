package standartclasses.StringClass.StringBuilder;

public class PersonApp {
    public static void main(String[] args) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Muhammad");
        stringBuilder.append("Yusuf");
        stringBuilder.append("Aulia");

        String fullName = stringBuilder.toString();
        System.out.println(stringBuilder.getClass());
        System.out.println(fullName);

        StringBuffer stringBuffer = new StringBuffer();
        stringBuilder.append("Muhammad");
        String firstName = stringBuffer.toString();
    }
}
