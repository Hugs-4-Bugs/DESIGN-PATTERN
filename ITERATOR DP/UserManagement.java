import java.util.ArrayList;

public class UserManagement {

    private ArrayList<User> userList = new ArrayList<>();

    public void addUser(User user) {
        userList.add(user);
    }
    
    // public void removeUser(User user) {
    //     userList.remove(user);
    // }

    public User getUser(int index) {
        // for (User user : userList) {
        //     if (user.getUserId().equals(userId)) {
        //         return user;
        //     }
        // }
        return userList.get(index);
    }



    public MyIterator getIterator() {
        return new MyIteratorImpl(userList);
    }
}