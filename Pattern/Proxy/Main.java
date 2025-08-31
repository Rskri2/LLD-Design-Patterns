package Pattern.Proxy;

public class Main {
    public static void main(String[] args) {
        EmployeeProxy employeeProxy = new EmployeeProxy();
        try{
            employeeProxy.create("USER", new Employee("USER"));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        try{
            employeeProxy.create("ADMIN", new Employee("USER"));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
