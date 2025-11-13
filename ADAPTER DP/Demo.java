public class Demo{
    public static void main(String[] args) {
        System.out.println("Program Started");


        /**  suppose we dont have charger (ChargerXYZ) to charge the Iphone16. We have only DkCharger to charge the android phone
             but Iphone16 is using the ChargerXYZ to charge the phone. So, we need to create a new class that implements the AppleCharger interface
             but we can't change the code of Iphone16 because if we change the code then we will have to change the code of DkCharger as well.
             So, we will create a new class ChargerXYZ that implements the AppleCharger interface and then we will pass the object of ChargerXYZ to the Iphone16
        */

        // AppleCharger appleCharger = new ChargerXYZ();  // ChargerXYZ is used to charge the Iphone16 only when we have the ChargerXYZ



    // IMPLEMENTATION OF ADAPTER DESIGN PATTERN TO CHARGE THE Iphone16 USING THE ANDROID CHARGER WITH THE HELP OF ADAPTER DESIGN PATTERN    
        // creating object of AdapterCharger and passing the object of DkCharger to it
        // now we are using the AdapterCharger instead of the AppleCharger (ie. ChargerXYZ)
        AppleCharger appleCharger = new AdapterCharger(new DkCharger());  // AdapterCharger is taking the android charger and providing the apple charger

        Iphone16 iphone16 = new Iphone16(appleCharger);

        iphone16.chargeIphone();  // method call to charge the phone
        
    }
}