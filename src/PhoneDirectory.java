import java.util.*;

public class PhoneDirectory {
    public static void main(String[] args) {

        HashMap<String,String> phoneBook = new HashMap<>();

        phoneBook.put("Rahul","9876543210");
        phoneBook.put("Amit","9123456780");
        phoneBook.put("Neha","9988776655");

        String name = "Amit";

        if(phoneBook.containsKey(name)){
            System.out.println("Phone number: " + phoneBook.get(name));
        } else {
            System.out.println("Contact not found");
        }
    }
}