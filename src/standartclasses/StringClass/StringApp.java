package standartclasses.StringClass;

public class StringApp {
    public static void main(String[] args) {
        String name = "Muhammad Yusuf Aulia";
        String[] names = name.split("");
        char[] charNames = name.toCharArray();

        for(char charName:charNames) {
            System.out.println(charName);
        }

        for(String item:names) {
            System.out.println(item);
        }

        System.out.println(name.toLowerCase());
        System.out.println(name.toUpperCase());
        System.out.println(name.length());
        System.out.println(name.startsWith("M"));
        System.out.println(name.endsWith("A"));
    }
}
