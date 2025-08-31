package Pattern.Proxy;

public class EmployeeProxy implements EmployeeDao{
    EmployeeImpl employee;
    public EmployeeProxy(){
        this.employee = new EmployeeImpl();
    }
    @Override
    public void create(String client, Employee emp)throws Exception {

        if(client.equals("ADMIN")){
            employee.create(client,emp);
            return;
        }
        throw new Exception("Access denied");
    }

    @Override
    public void delete(String client, int employeeId) throws  Exception{
        if(client.equals("ADMIN")){
            employee.delete(client, employeeId);
            return;
        }
        throw new Exception("Access denied");
    }

    @Override
    public Employee get(String client, int employeeId) throws Exception{
        if(client.equals("ADMIN") ||client.equals("USER")){
            return  employee.get(client, employeeId);
        }
        throw new Exception("Access denied");
    }
}
