package Pattern.Fascade;

public class EmployeeDAO {
    public void delete(int id){
        System.out.println("Deleting id");
    }
    public void create(int id){
        System.out.println("Creating id");
    }
    public void details(int id){
        System.out.println("Fetching Details");
    }
}
