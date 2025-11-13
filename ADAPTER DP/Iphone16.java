public class Iphone16{

    private AppleCharger appleCharger;

    // constructor for Iphone16
    public Iphone16(AppleCharger appleCharger){
        this.appleCharger = appleCharger;
    }

    public void chargeIphone(){
        
// the moment Iphone16 will call the chargeIphone method then it will call and use the variable of AppleCharger
        appleCharger.chargePhone();  


    }
}