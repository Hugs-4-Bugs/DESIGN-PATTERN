import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws NumberFormatException, IOException {

/**
 * We can use Subject instead of YouTubeChannel in the main class. and
 * we can use Observer instead of Subscriber in the main class. as shown in the example below
 */

// TASK: implement the unsubscribe method as choice = 4 


        // YouTubeChannel channel = new YouTubeChannel();
//      // OR
        // Subject channel = new YouTubeChannel();

        // Observer aman = new Subscriber();
        // Observer raman = new Subscriber();
        // channel.subscribe(aman);
        // channel.subscribe(raman);
        // channel.notifyChanges();



        // OR WE CAN ALSSO WRITE LIKE THIS

      Subject channel = new YouTubeChannel();
    //   OR
    //   YouTubeChannel channel = new YouTubeChannel();

        Subscriber aman = new Subscriber("Aman");
        Subscriber raman = new Subscriber("Raman");

        channel.subscribe(aman);
        channel.subscribe(raman);

        channel.notifyChanges("Learn code with Prabhat");  // notify all the subscribers that the channel has uploaded a new video
        // channel.notifyChanges("Spring boot course");




        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        while(true){
            System.out.println("Press 1 to Upload Video");
            System.out.println("Press 2 to create new Subscriber");
            System.out.println("Press 3 to Unsubscriber");
            System.out.println("Press 4 to exit");
            
            int choice = Integer.parseInt(br.readLine());

            if(choice == 1){
                // code for upload new video
                System.out.println("Enter the title of the video ");
                String videoTitle = br.readLine();
                channel.notifyChanges(videoTitle);
            
            } else if(choice == 2){
                //code to create new subscriber
                System.out.println("Enter the name of the subscriber: ");
                String subsName = br.readLine();
                Subscriber newSubs = new Subscriber(subsName);
                // Observer newSubs = new Subscriber(subsName);
                channel.subscribe(newSubs);

                
            } else if (choice == 3) {
                // Code to unsubscribe a subscriber
                System.out.println("Enter the name of the subscriber to unsubscribe: ");
                String subsName = br.readLine();
                
                // Finding the subscriber in the list
                Observer subscriberToRemove = null;
                for (Observer ob : ((YouTubeChannel) channel).observers) {
                    if (ob instanceof Subscriber && ((Subscriber) ob).name.equals(subsName)) {
                        subscriberToRemove = ob;
                        break;
                    }
                }
        
                if (subscriberToRemove != null) {
                    channel.unsubscribe(subscriberToRemove);
                    System.out.println(subsName + " has been unsubscribed.");
                } else {
                    System.out.println("Subscriber not found.");
                }

            } else if(choice == 4){
                // exit
                System.out.println("Thank you for using our App"); 
                break;

            } else {
                System.out.println("Invalid Input");  // exit wrong input

            }
        }
    } 
}

