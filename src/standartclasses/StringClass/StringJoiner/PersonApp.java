package standartclasses.StringClass.StringJoiner;

import java.util.StringJoiner;

public class PersonApp {
    public static void main(String[] args) {
        StringJoiner stringJoiner = new StringJoiner("||");
        String[] names = {"Muhammad","Yusuf","Aulia"};
        stringJoiner.add(names[0]);
        stringJoiner.add(names[1]);
        stringJoiner.add(names[2]);

        System.out.println(stringJoiner);
    }
}
