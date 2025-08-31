package Pattern.Fascade;

public class EmployeeFacade {
    EmployeeDAO employeeDao;
    public EmployeeFacade(){
        this.employeeDao = new EmployeeDAO();
    }
    public void details(int id){
        employeeDao.details(id);
    }
}
