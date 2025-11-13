public class AndroidDeveloper implements Employee {

    @Override    // even if we don't have this annotation it will work
    public int salary() {
        System.out.println("Salary of Android Developer");
        return 10000;
    }
    
}
