/**
 * The `NetworkConnection` class represents a network connection with IP address, important data, and a
 * list of domains, providing methods to load data and clone the object with deep copy implementation.
 */
import java.util.List;
import java.util.ArrayList;

public class NetworkConnection implements Cloneable{
    // creating the object of NetworkConnection class is costly / complicated 

    private String ipAddress;
    private String impData; 

    
    public String getIpAddress() {
        return ipAddress;
    }
    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }
    public String getImpData() {
        return impData;
    }
    public void setImpData(String impData) {
        this.impData = impData;
    }
  


    public void LoadImportantData() throws InterruptedException {
        this.impData = "This is important data";
        // here we have specified the 5 secoond time to load the important data from the network connection to create the clone of the original object
        // sleep for a little while before continuing to load important data from the network connection or to create the clone of original object
         Thread.sleep(5000);
    }


    // the toString method is used to convert the object to string and print it in console
    @Override
    public String toString() {
        return "NetworkConnection [ipAddress=" + ipAddress + ", impData=" + impData + "]";    
        
    }


    // this method is used to clone the object and return a new instance of the object that we have already created
    @Override
    protected Object clone() throws CloneNotSupportedException {
         return super.clone();

    }
}