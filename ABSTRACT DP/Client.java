public class Client {
    public static void main(String[] args) {
        

        // i want to get android developer data
        Employee e1 = EmployeeFactory.getEmployee(new AndroidDevFactory());
        e1.role();


        // i want to get web developer data
        Employee e2 = EmployeeFactory.getEmployee(new WebDevFactory());
        e2.role();


        Employee e3 = EmployeeFactory.getEmployee(new ManagerFactory());
        e3.role();
    }
}
