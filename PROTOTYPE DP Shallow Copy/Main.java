/**
 * The Main class demonstrates the use of the prototype design pattern in Java to create cloned
 * instances of NetworkConnection objects.
 */

public class Main {

    public static void main(String[] args) throws InterruptedException {
        
        System.out.println("Creatign object using prototype design pattern");
        

        // this is our original object, of which we will make the clone and use it to create a new object 
        NetworkConnection connection1 = new NetworkConnection();
        connection1.setIpAddress("192.642.4.7");
        connection1.LoadImportantData();
        
        System.out.println(connection1);

       // cloning the object using clone() method
        
        NetworkConnection connection2 = null;
        NetworkConnection connection3 = null;
        try {
             connection2 = (NetworkConnection) connection1.clone();
             connection3 = (NetworkConnection) connection1.clone();
             
             System.out.println(connection2);  
            System.out.println(connection3);  
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
        }


    //  OR WE CAN ALSO WRITE LIKE THIS

    // try{
    //     NetworkConnection connection2 = (NetworkConnection) connection1.clone();
    //     NetworkConnection connection3 = (NetworkConnection) connection1.clone();
    //     System.out.println(connection2);
    //     System.out.println(connection3);
    // } catch (CloneNotSupportedException e) {
    //         e.printStackTrace();
    //     }

    }
    
}