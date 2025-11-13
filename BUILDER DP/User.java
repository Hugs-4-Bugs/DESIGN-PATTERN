class User {

/* 
     Builder Pattern is used to create the immutable instance 
     we will only make the getter of these properties so that the status ( UserName, emailId, userName ) should not be changed later (ie unchangable)
     and to make it unchangable we can also make the properties as final as follows:

*/
    private final String userId;
    private final String userName;
    private final String emailId;

    // OR we can also write like this:

    // private  String userId;
    // private  String userName;
    // private  String emailId;



    private User(UserBuilder builder){   // constructor
        // private constructor so that we can access the properties directly from the user class 

        this.userId = builder.userId;
        this.userName = builder.userName;
        this.emailId = builder.emailId;
    }

  
    public String getUserId() {
        return userId;
    }
    public String getUserName() {
        return userName;
    }
    public String getEmail() {
        return emailId;
    }



    // inner class to create the object

    // The toString method provides a simple string representation of the User object for easy printing.
    @Override
    public String toString() {
        return "User [emailId=" + emailId + ", userId=" + userId + ", userName=" + userName + "]";
    }


    public static class UserBuilder{
        private String userId;
        private String userName;
        private String emailId;


        public UserBuilder(){

        }

/* 
//  THIS METHOD IS USED TO CREATE THE OBJECT OF USER CLASS WITHOUT USING THE 'new' KEYWORD IN THE MAIN CLASS
        
         if we want to use builder or static method then we don't need to to create the object using new keyword again and again
         we can directly use the below method to create the object 
         since the below builder method is static so we can use it without creating the object of UserBuilder, by callng the calss name ('User') directly as in the Main class
*/      

        public static UserBuilder builder(){
            return new UserBuilder();
        }



        // here we will use method chaining to create the object
        public UserBuilder setUserId(String userId) {
            this.userId = userId;
            return this;
        }

        public UserBuilder setUserName(String userName) {
            this.userName = userName;
            return this;
        }

        public UserBuilder setEmail(String emailId) {
            this.emailId = emailId;
            return this;
        }

        public User build(){
            User user = new User(this);
              return user;
     
         }
    }

}