package OOPs.innerclass;

public class CompanyApp {
    public static void main(String[] args) {
        Company company = new Company();
        Company.Employee employee = company.new Employee();
        employee.setOuterName("AuliaCorp");

        System.out.println(company);
        System.out.println(company.getName());
        System.out.println(employee);
        System.out.println(employee.getName());
    }
}
