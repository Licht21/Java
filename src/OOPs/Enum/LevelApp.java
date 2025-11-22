package OOPs.Enum;

public class LevelApp {
    public static void main(String[] args) {
        Customer customer = new Customer();
        customer.level = Level.PREMIUM;
        System.out.println(customer.level);
        System.out.println(customer.level.getDescription());
    }
}
