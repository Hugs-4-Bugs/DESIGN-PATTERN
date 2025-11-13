public class Manager implements Employee {
    
    @Override
    public int salary() {
        return 100000;
    }
    
    @Override
    public String role() {
        System.out.println("I am a Manager");
        return "Manager";
    }
    
}
