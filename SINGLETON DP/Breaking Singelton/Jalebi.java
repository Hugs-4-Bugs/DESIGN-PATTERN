public class Jalebi {
    // Eager way of creating object of Jalebi constructor or eager way of creating singleton instance/object
    private static Jalebi jalebi = new Jalebi(); // here object will be created every time even if object is already created or not required 

    public static Jalebi getJalebi(){
        return jalebi;
    }
}