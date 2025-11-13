import java.io.Serializable;
import java.util.*;


// // ----------------------------------------------------------------------------------------------------------------------------
// // ----------------------------------------------------------------------------------------------------------------------------  

// // method 1 to break the singleton class ( Reflection API )

// public class Samosa {    // method 1 to break the singleton class ( Reflection API )

//     private static Samosa samosa;  // private static variable will not allow to create an object of Samosa 
//     // constructor
//         private Samosa() {  // private constructor will not allow to create an object of Samosa
//             if (samosa != null){  // if object is already initialized then throw exception
//                 throw new RuntimeException("Cannot create, please use getSamose method");
//             }
  
//         }
// // In this case, the synchronized block is used inside the method to create the object.
// // this way we can safely create the object of Samosa class without synchronization overhead of the whole method.
// // But the problem is that every time a thread calls the method, it will have to wait for the lock to be released by the previous thread.
//     public static  Samosa getSamosa() {

//         if (samosa == null) {  // first check if object is already created or not
//             synchronized (Samosa.class) {
//                 if (samosa == null) {  // second check if object is already created then throw exception
//                     samosa = new Samosa();
//                 }
//             }
//         }
//         return samosa;
//     }
// }




// ----------------------------------------------------------------------------------------------------------------------------

// // OR WE CAN USE ENUM TO CREATE SINGLETON OBJECT as

// public enum Samosa {
//     INSTANCE;
// //     public void display(){
// //       System.out.println("Singleton object created using Enum");
// //    }
// }


















//  ----------------------------------------------------------------------------------------------------------------------------
//  ----------------------------------------------------------------------------------------------------------------------------

//     // // method 2 to break the singleton class. 
//     // Serializable interface is used to serialize the object of Samosa class


// import java.io.Serializable;
// import java.util.*;

// public class Samosa implements Serializable{ // method 2 to break the singleton class. Serializable interface is used to serialize the object of Samosa class

//     private static Samosa samosa;  // private static variable will not allow to create an object of Samosa 
//     // constructor
//         private Samosa() {  // private constructor will not allow to create an object of Samosa
//             if (samosa != null){  // if object is already initialized then throw exception
//                 throw new RuntimeException("Cannot create, please use getSamose method");
//             }
  
//         }
// // In this case, the synchronized block is used inside the method to create the object.
// // this way we can safely create the object of Samosa class without synchronization overhead of the whole method.
// // But the problem is that every time a thread calls the method, it will have to wait for the lock to be released by the previous thread.
// public static  Samosa getSamosa() {

//         if (samosa == null) {  // first check if object is already created or not
//             synchronized (Samosa.class) {
//                 if (samosa == null) {  // second check if object is already created then throw exception
//                     samosa = new Samosa();
//                 }
//             }
//         }
//         return samosa;
//     }



//     // implementation of of serialization and deserialization methods (2nd way to break singleton pattern)

//     // This method is called during deserialization to ensure that the singleton instance is used.
//     // it is important to ensure that the object is not created again during deserialization.ie. 
//     // before serialization and after deserialization of the object the object should be same. 
//     // (comapre the hash code of the object before and after serialization and deserialization)
//     // if we don't use this method then the object will be created again during deserialization and we will have two objects of Samosa class.
//     private Object readResolve() {
//         return samosa;
//         }
// }























// // ----------------------------------------------------------------------------------------------------------------------------
// // ----------------------------------------------------------------------------------------------------------------------------

    // // method 3 to break the singleton class. 
    // Cloning is used to break the singleton pattern


    import java.io.Serializable;
    import java.util.*;
    
    public class Samosa implements Serializable, Cloneable { 
    
        private static Samosa samosa;  // private static variable will not allow to create an object of Samosa 
        // constructor
            private Samosa() {  // private constructor will not allow to create an object of Samosa
                if (samosa != null){  // if object is already initialized then throw exception
                    throw new RuntimeException("Cannot create, please use getSamose method");
                }
      
            }
    // In this case, the synchronized block is used inside the method to create the object.
    // this way we can safely create the object of Samosa class without synchronization overhead of the whole method.
    // But the problem is that every time a thread calls the method, it will have to wait for the lock to be released by the previous thread.
    public static  Samosa getSamosa() {
    
            if (samosa == null) {  // first check if object is already created or not
                synchronized (Samosa.class) {
                    if (samosa == null) {  // second check if object is already created then throw exception
                        samosa = new Samosa();
                    }
                }
            }
            return samosa;
        }
//     // This method is called during deserialization to ensure that the singleton instance is used.
//     // it is important to ensure that the object is not created again during deserialization.ie. 
//     // before serialization and after deserialization of the object the object should be same. 
//     // (comapre the hash code of the object before and after serialization and deserialization)
//     // if we don't use this method then the object will be created again during deserialization and we will have two objects of Samosa class.

        private Object readResolve() {
            return samosa;
        }



        // implementation of of cloning methods (3rd way to break singleton pattern)
        // This method is called during cloning to ensure that the singleton instance is used.
        // we have used the @Override method to override the clone() method of the Object class. because the clone() method is protected in the Object class.  
        @Override
        public Object clone() throws CloneNotSupportedException {
            // return super.clone();  // clone the object of Samosa class using super.clone() method

            // or directlt return the object of Samosa class as: 
            return samosa;  // return the object of Samosa class
        }
           
    }










