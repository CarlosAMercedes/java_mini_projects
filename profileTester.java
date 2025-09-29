
/**
 * Tester to make sure class profile works
 *
 * @author Carlos Mercedes
 * @version 20250213
 */
public class profileTester
{   
    //Main method
    public static void main(String[] args){
     
    //Tester profiles    
    profile p1 = new profile("Eugene Krabs", 52, "KrustyKrab321", "dollar123", 0, 0);
    profile p2 = new profile("Squidward Tentacles", 32,"Clarinet123","password123", 0, 0);
    
    //Return prof. p1
    System.out.println("Name: " + p1.getName());
    System.out.println("Age: " + p1.getAge());
    System.out.println("Username: " + p1.getUserName());
    System.out.println("Password: " + p1.getPassWord());
    System.out.println("Current Friends: " + p1.getCurrentFriends());
    System.out.println("All Friends: " + p1.getAllFriends());
    System.out.println("Deleted Friends: " + p1.getEnded() + "\n");
    
    //Return prof. p2
    System.out.println("Name: " + p2.getName());
    System.out.println("Age: " + p2.getAge());
    System.out.println("Username: " + p2.getUserName());
    System.out.println("Password: " + p2.getPassWord());
    System.out.println("Current Friends: " + p2.getCurrentFriends());
    System.out.println("All Friends: " + p2.getAllFriends());
    System.out.println("Deleted Friends: " + p2.getEnded() + "\n");
    
    //Set variables
    p1.setName("Spongebob Squarepants");
    p1.setAge(28);
    p1.setUserName("Spongebob123");
    p1.setPassword("Spatula456");
    
    p2.setName("Sandy Cheeks");
    p2.setAge(33);
    p2.setUserName("xXKarateXx");
    p2.setPassword("Texas321");
    
    //Return new prof. p1
    System.out.println("Name: " + p1.getName());
    System.out.println("Age: " + p1.getAge());
    System.out.println("Username: " + p1.getUserName());
    System.out.println("Password: " + p1.getPassWord());
    System.out.println("Current Friends: " + p1.getCurrentFriends());
    System.out.println("All Friends: " + p1.getAllFriends());
    System.out.println("Deleted Friends: " + p1.getEnded() + "\n");
    
    //Return new prof. p2
    System.out.println("Name: " + p2.getName());
    System.out.println("Age: " + p2.getAge());
    System.out.println("Username: " + p2.getUserName());
    System.out.println("Password: " + p2.getPassWord());
    System.out.println("Current Friends: " + p2.getCurrentFriends());
    System.out.println("All Friends: " + p2.getAllFriends());
    System.out.println("Deleted Friends: " + p2.getEnded() + "\n");
    
    //Add some friends
    p1.addFriend();
    p1.addFriend();
    p1.addFriend();
    p1.addFriend();
    p1.addFriend();
    p1.addFriend();
    p1.addFriend();
    p1.addFriend();
    p1.addFriend();
    p1.addFriend();
    
    p2.addFriend();
    p2.addFriend();
    p2.addFriend();
    p2.addFriend();
    p2.addFriend();
    p2.addFriend();
    p2.addFriend();
    
    //Return friend count and ensure friends were added
    System.out.println("Testing Friend count for both profiles after adding friends: " + "\n" + 
    "Spongebob current friends: " + p1.getCurrentFriends() + " Spongebob all friends: " + p1.getAllFriends() + 
    "\n" + "Sandy current friends: " + p2.getCurrentFriends() + " Sandy all friends: " + p2.getAllFriends());
    
    //Remove some friends
    p1.subtractEnd();
    p1.subtractEnd();
    p1.subtractEnd();
    p1.subtractEnd();
    
    p2.subtractEnd();
    p2.subtractEnd();
    p2.subtractEnd();
    
    //Return friend count and number of deleted friends
    System.out.println("\n" + "Testing Friend count for both profiles after removing friends: ");
    System.out.println("Spongebob current friends: " + p1.getCurrentFriends() + " Spongebob deleted friends: " + p1.getEnded() + "\n" + 
    "Sandy current friends: " + p2.getCurrentFriends() + " Sandy deleted friends: " + p2.getEnded()); 
    
    }
}
