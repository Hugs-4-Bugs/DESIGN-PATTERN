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
    // here domains is reference of object of List interface and we are creating the object of ArrayList class (ie reference = domain, object = ArrayList )
    private List<String> domains = new ArrayList<>();  

    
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
    public List<String> getDomains() {
        return domains;
    }
    public void setDomains(List<String> domains) {
        this.domains = domains;
    }


    public void LoadImportantData() throws InterruptedException {
        this.impData = "This is important data";

        domains.add("www.google.com");
        domains.add("www.facebook.com");
        domains.add("www.instagram.com");
        domains.add("www.twitter.com");
        domains.add("www.linkedin.com");

        // here we have specified the 5 secoond time to load the imp data from the network connection to create the clone of the original object
        Thread.sleep(5000);   // sleep for a little while before continuing to load important data from the network connection or to create the clone of original object

        // it takes a long time to load for example 5 second
    }




    // the toString method is used to convert the object to string and print it in console
    @Override
    public String toString() {
        // return "NetworkConnection [ipAddress=" + ipAddress + ", impData=" + impData + "]";    
        return this.ipAddress + " : " + this.impData + " : " + this.domains;
        
    }


    // this method is used to clone the object and return a new instance of the object that we have already created
    @Override
    protected Object clone() throws CloneNotSupportedException {
        // TODO Auto-generated method stub


// this is custom logic to clone the object (ie. deep copy implementation)
    NetworkConnection networkConnection = new NetworkConnection();
    networkConnection.setIpAddress(this.getIpAddress());
    networkConnection.setImpData(this.getImpData());    

    for(String d : this.getDomains()){
        networkConnection.getDomains().add(d);
    }
        return networkConnection;
    }
}
