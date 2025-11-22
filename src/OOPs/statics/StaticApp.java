package OOPs.statics;

public class StaticApp {
    public static void main(String[] args) {
        System.out.println(Constant.name);
        System.out.println(MathUtil.sum(1,2,3,4,5));
        Company.Employee employee = new Company.Employee("Muhammad Yusuf Aulia");
        System.out.println(employee.getName());
        System.out.println(Application.PROCESSOR);
    }
}
