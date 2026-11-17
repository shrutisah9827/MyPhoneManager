package MyPhoneManager;

public class ContactsManager {
    // Fields:
    Contact [] myFriends;
    int friendsCount;

    // Constructor:
    ContactsManager(){
        friendsCount = 0;
        myFriends = new Contact[500];
    }

    // Methods:
    void addContact(Contact contact){
        myFriends[friendsCount] = contact;
        friendsCount++;
    }

    Contact searchContact(String searchName){
        for(int i=0; i<friendsCount; i++){
            if(myFriends[i].name.equals(searchName)){
                return myFriends[i];
            }
        }
        return null;
    }

    public static void main(String [] args){
        // Create the ContactsManager object
        ContactsManager myContactsManager = new ContactsManager();
        // Create a new Contact object for James
        // Create a new Contact object for Riyanshi
        Contact friendRiyanshi = new Contact();
        friendRiyanshi.name = "Riyanshi";
        friendRiyanshi.phoneNumber = "0012223333";
        myContactsManager.addContact(friendRiyanshi);

        // Create a new Contact object for Sudikshya
        Contact friendSudikshya = new Contact();
        friendSudikshya.name = "Sudikshya";
        friendSudikshya.phoneNumber = "987654321";
        myContactsManager.addContact(friendSudikshya);

        // Create a new Contact object for Aayu
        Contact friendAayu = new Contact();
        friendAayu.name = "Aayu";
        friendAayu.phoneNumber = "5554440001";
        myContactsManager.addContact(friendAayu);

        // Now let's try to search of a contact and display their phone number
        Contact result = myContactsManager.searchContact("Aayu");
        System.out.println(result.phoneNumber);
        Contact result2 = myContactsManager.searchContact("Sudikshya");
        System.out.println(result2.phoneNumber);
        System.out.println(myContactsManager.friendsCount);
    }
}
