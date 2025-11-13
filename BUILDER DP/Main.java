public class Main {
    public static void main(String[] args) {
        User user1 = new User

        // Builder pattern for creating the object
        .UserBuilder()
        .setEmail("mailtoprabhat72@gmail.com")
        .setUserId("Sharma123@")
        .setUserName("Prabhat")
        .build();

        // System.out.println(user.getUserId());  // Output: Sharma123@
        System.out.println(user1);  // Output:  User [ email= "mailtoprabhat72@gmail.com", userId = "Sharma123@", userName = "Prabhat72"]
        // System.out.println(user.getUserName());  // Output: Prabhat72
        // System.out.println(user.getEmail());  // Output: mailtoprabhat72@gmail.com


        

/*
 the below method for user2 contains the optional parameters that means if you skip any of the parameter 
 like setEmail, setUserId, setUserName etc then it will not give any error and also order doesn't matter you 
 can write the parameters in any order. and the parameter you will skip here then that field will be null
*/

        // User user2 = User.UserBuilder.builder()
        // .setEmail("viveksharma@gmail.com")
        // .setUserId("Vivek12@")
        // .setUserName("Vivek")
        // .build();

        // System.out.println(user2.getUserName());  



/* 
         we can only get the information of user but we can't set the information of user. see below example

        user2.setUserName("Vivek Sharma");  // Error: The method setUserName(String) is undefined for the type User

*/
    }
    
}
