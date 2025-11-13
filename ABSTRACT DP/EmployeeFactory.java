public class EmployeeFactory {
    

    // to get the employee data from the factory 
    public static Employee getEmployee(EmployeeAbstractFactory factory) {
        return factory.createEmployee();

    }
}
