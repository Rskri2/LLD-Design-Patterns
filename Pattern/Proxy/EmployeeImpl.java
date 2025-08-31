package Pattern.Proxy;

public class EmployeeImpl implements EmployeeDao{
    @Override
    public void create(String client,Employee employee) throws Exception {
        System.out.println("Created employee with");
    }

    @Override
    public void delete(String client, int employeeId) {
        System.out.println("Deleted employee"+employeeId);
    }

    @Override
    public Employee get(String client, int employeeId) {
        System.out.println("Getting data from DB");
        return new Employee(employeeId);
    }
}
