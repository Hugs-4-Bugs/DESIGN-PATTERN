public class Samosa {
    private static Samosa samosa;  // private static variable will not allow to create an object of Samosa 
    // constructor
     // public Samosa() {
        private Samosa() {  // private constructor will not allow to create an object of Samosa

    }
    /** 
     Lazy way of creating object of Samosa constructor or lazy way of creating singleton instance/object
     way will create object when we call the method and return the same object every time.
     but the problem is thread safety and performance issue with this way of creating singleton object
     to resolve this issue we can use synchronized keyword with method or block or we can use double check locking mechanism
    */

// 1. Not thread safe

    // public static Samosa getSamosa() {   
 // private static Samosa getSamosa() {  // private method will not allow to create an object of Samosa








//  2 . Thread safe using synchronized keyword with method

// but Synchronization is a costly operation that can reduce the performance of an application. 
// When used with a method, it makes the entire method synchronized, preventing multiple threads 
// (e.g., t1, t2, t3, t4, etc.) from accessing the method concurrently. 
// In this case, it implements the lazy way of creating the object.
    // public static synchronized Samosa getSamosa() {






// 3. Thread safe using synchronized keyword with block

// In this case, the synchronized block is used inside the method to create the object.
// this way we can safely create the object of Samosa class without synchronization overhead of the whole method.
// But the problem is that every time a thread calls the method, it will have to wait for the lock to be released by the previous thread.
public static  Samosa getSamosa() {

        if (samosa == null) {
            synchronized (Samosa.class) {
                if (samosa == null) {
                    samosa = new Samosa();
                }
            }
        }
        return samosa;
    }
}