
// this is parent class of all the clients

public class DeveloperClient {

    public static void main(String[] args) {



    //     // the problem with this code is that we are creating the object of AndroidDeveloper class directly which is not a good practice
    //     // this is tightly coupled with the AndroidDeveloper class itself since we are creating the object of
    //     // AndroidDeveloper class directly from the DeveloperClient class and we can't change the properties or parameters


    //     Employee employee = new AndroidDeveloper();  

    // // but our class is tightly coupled with the AndroidDeveloper class and it has to create the object of AndroidDeveloper class directly byself for each Employee to get the salary
    // // and to solve this we will create a new class to remove the responsibility of creating the object from this client and for that we will factory design pattern as:





    // create new class : EmployeeFactory.java class and create new instance of Employee as:





    // Employee employee = new EmployeeFactory().getEmployee("Android");
    // // System.out.println(employee);
    // employee.salary();



    // OR

    // if u give extra space between "" and wrong empType you have specified in EmployeeFactory.java class then it will throw null pointer exception
    Employee employee = new EmployeeFactory().getEmployee("Android"); 
    System.out.println(employee);
    int salary = employee.salary();
    System.out.println("Salary: "+ salary);



    // if u give extra space between "" and wrong empType you have specified in EmployeeFactory.java class then it will throw null pointer exception
    Employee employee2 = new EmployeeFactory().getEmployee("Web");  
    System.out.println(employee);
    int salary2 = employee2.salary();
    System.out.println("Salary: "+ salary2);

    // the above method to create employee instance is loosely coupled with the AndroidDeveloper class and we can change the properties or parameters (same for other classes that will be created)


        
    }
    
}
