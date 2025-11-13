public class Example {
    public static void main(String[] args) {
    // private static void main(String[] args){  // private main method will not allow to run the program

        // new Samosa(); // Error: The constructor Samosa() is not visible
        Samosa samosa1 = Samosa.getSamosa(); // Samosa object created
        System.out.println(samosa1.hashCode());


        Samosa samosa2 = Samosa.getSamosa(); // Samosa object already created
        System.out.println(samosa2.hashCode());


        System.out.println(Jalebi.getJalebi().hashCode()); // Jalebi object created
        System.out.println(Jalebi.getJalebi().hashCode()); // Jalebi object created
    }
}