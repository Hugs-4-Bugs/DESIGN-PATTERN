public interface Observer {

    /** 
     This method will be called by the Subject (for example: Your Youtube channel) 
     to notify the observers when subject changes
    */
    void notified(String title);
    
    
}
