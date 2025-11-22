package standartclasses.StringClass.StringTokenizer;

import java.util.StringTokenizer;

public class PersonApp {
    public static void main(String[] args) {
        String name = "Muhammad Yusuf Aulia";

        StringTokenizer stringTokenizer = new StringTokenizer(name," ");

        while(stringTokenizer.hasMoreTokens()) {
            String token = stringTokenizer.nextToken();
            System.out.println(token);
        }
    }
}
