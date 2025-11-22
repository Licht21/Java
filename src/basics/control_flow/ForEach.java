package basics.control_flow;

public class ForEach {
    public static void main(String[] args) {
        String[] names = {
                "Muhammad",
                "Yusuf",
                "Aulia"
        };

        for (String name:names) {
            System.out.println(name);
        }
    }
}
