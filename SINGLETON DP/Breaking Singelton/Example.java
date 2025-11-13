import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Constructor;





// /*
//  * Different ways to break the singletons in Java 
//  * 
//  * 1. Reflection API
//  * Solution: if object is already initialized then throw exception from inside constructor
 
//  * 2. Serialization and Deserialization
//  * Solution: implement readResolve() method in the class

//  * 3. Cloning
//  * Solution: override clone() method and throw exception
//  */





// // ----------------------------------------------------------------------------------------------------------------------------
// // ----------------------------------------------------------------------------------------------------------------------------


// 1. Reflection API
//   Solution: if object is already initialized then throw exception from inside constructo



// public class Example {
//     public static void main(String[] args) throws Exception {
//     // private static void main(String[] args){  // private main method will not allow to run the program


//         // // new Samosa(); // Error: The constructor Samosa() is not visible
//         // Samosa samosa1 = Samosa.getSamosa(); // Samosa object created
//         // System.out.println(samosa1.hashCode());


//         // Samosa samosa2 = Samosa.getSamosa(); // Samosa object already created
//         // System.out.println(samosa2.hashCode());


//         // System.out.println(Jalebi.getJalebi().hashCode()); // Jalebi object created
//         // System.out.println(Jalebi.getJalebi().hashCode()); // Jalebi object created

//         Samosa s1 = Samosa.getSamosa();
//         System.out.println(s1.hashCode());

//         Constructor<Samosa> constructor = Samosa.class.getDeclaredConstructor(); // Reflection API
//         constructor.setAccessible(true); // since constructor is private and we are accessing it from outside the class then we need to set it accessible property to true so that we can access it.
//         Samosa s2 = constructor.newInstance(); // Reflection API
//         System.out.println(s2.hashCode());

//     }
// }






// // ----------------------------------------------------------------------------------------------------------------------------

// // since we have made the class as enum so we can access the object of Samosa class using INSTANCE keyword
//         Samosa s1 = Samosa.INSTANCE;
//         System.out.println(s1.hashCode());


//     }
// }


// ----------------------------------------------------------------------------------------------------------------------------
// ----------------------------------------------------------------------------------------------------------------------------
























// // // 2. Serialization and Deserialization
// // //   Solution: implement readResolve() method in the class

// public class Example {
//     public static void main(String[] args) throws Exception {
//     // private static void main(String[] args){  // private main method will not allow to run the program


//     // method for serialization
//     Samosa samosa = Samosa.getSamosa();
//     System.out.println(samosa.hashCode());
//     ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("abc.ob"));
//     oos.writeObject(samosa);

//     System.out.println("Serialization done");


    
//     // method for deserialization
//     ObjectInputStream ois = new ObjectInputStream(new FileInputStream("abc.ob"));
//     Samosa s2 = (Samosa) ois.readObject();
//     System.out.println(s2.hashCode());
//     }
// }























// // ----------------------------------------------------------------------------------------------------------------------------
// // ----------------------------------------------------------------------------------------------------------------------------

// // // 3. Cloning
// // //   Solution: clone the  object of Samosa class


public class Example {
    public static void main(String[] args) throws Exception, CloneNotSupportedException {
    // private static void main(String[] args){  // private main method will not allow to run the program


    // method for serialization
    Samosa samosa = Samosa.getSamosa();
    System.out.println(samosa.hashCode());
    
    // method for deserialization
    Samosa s2 = (Samosa) samosa.clone();
    System.out.println(s2.hashCode());
    
    }
}