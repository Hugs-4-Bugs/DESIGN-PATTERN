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



        // System.out.println(connection1);


/* 
         cloning the object using clone() method
        we need to make the NetworkConnection class clonable and override the clone method 
 */
        



    NetworkConnection connection2 = null;
    NetworkConnection connection3 = null;
        try {
             connection2 = (NetworkConnection) connection1.clone();
             connection3 = (NetworkConnection) connection1.clone();

// Deep clone of the object: making changes in the cloned object will not affect the original object
             System.out.println(connection1);  // output: 192.642.4.7 : This is important data : [www.google.com, www.facebook.com, www.instagram.com, www.twitter.com, www.linkedin.com]
             connection1.getDomains().remove(0);   // removing the first element from the list of domains
             System.out.println(connection1); // output: 192.642.4.7 : This is important data : [www.facebook.com, www.instagram.com, www.twitter.com, www.linkedin.com]

            System.out.println(connection2);  // output: 192.642.4.7 : This is important data : [www.google.com, www.facebook.com, www.instagram.com, www.twitter.com, www.linkedin.com]
            System.out.println(connection3);  // output: 192.642.4.7 : This is important data : [www.google.com, www.facebook.com, www.instagram.com, www.twitter.com, www.linkedin.com]
        } catch (CloneNotSupportedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }




    //  OR WE CAN ALSO WRITE LIKE THIS

    // try{
    //     NetworkConnection connection2 = (NetworkConnection) connection1.clone();
    //     NetworkConnection connection3 = (NetworkConnection) connection1.clone();
    // System.out.println(connection2);
    // System.out.println(connection3);
    //     } catch (CloneNotSupportedException e) {
    //         // TODO Auto-generated catch block
    //         e.printStackTrace();
    //     }


 
    }
    
}
