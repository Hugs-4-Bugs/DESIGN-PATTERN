interface Subject {

    // Observer is subscriber only
    void subscribe(Observer ob);
    void unsubscribe(Observer ob);    // the one who unsubscribed

    // notifyChanges method will be called to notify all the observers/subscribers
    void notifyChanges(String title);
    
    
}