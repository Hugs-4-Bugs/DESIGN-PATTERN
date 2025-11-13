public class AdapterCharger implements AppleCharger{

/**  we need this [private AndroidCharger androidCharger;] because we need to use the method of AndroidCharger in the  
 chargePhone method of AppleCharger to charge the Iphone16 with android charger (ie DkCharger)
*/
    private AndroidCharger androidCharger;   


    // constructor for AdapterCharger (for making it loose coupling)
    public AdapterCharger(AndroidCharger androidCharger){
        this.androidCharger = androidCharger; 
    }

    @Override
    public void chargePhone() {
        androidCharger.chargeAndroidPhone(); // chargeAndroidPhone() is the method of AndroidCharger
        System.out.println("Charging Iphone16 with Adapter");
    }
    
}

