// this class will have factory method which will return the objects of Employee based on the input 

public class EmployeeFactory {

    // get the employee object based on the input
    public static Employee getEmployee(String empType) {
        // if (empType.trim().equalsIgnoreCase("Android")) {        // we can also write like this 
          if (empType.equals("Android")) {
            return new AndroidDeveloper();

        // } else if (empType.trim().equalsIgnoreCase("Web")) {      // we can also write like this
        } else if (empType.equals("Web")) {
            return new WebDeveloper();
        } else {
            return null;
        }
    }
    
}
