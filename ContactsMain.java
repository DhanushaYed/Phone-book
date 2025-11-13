import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class ContactsMain {

    List<Contact> l = new ArrayList<>();

    void addIntoFile(FileWriter fr, Contact c){
        try {
            fr.write("Name : "+c.name+"----Type : "+c.t+"----Phone Number : "+c.phnum+"\n");
        } catch (IOException e) {}
    }

    void addContact(Contact c){
        try {
            l.add(c);
            FileWriter fr = new FileWriter("contacts.txt",true);
            addIntoFile(fr, c);
            System.out.println("Contact added!");
            fr.close();
        } catch(Exception e) {};
    }

    void searchContact(String nm){
        for(Contact c:l){
            if(nm.equals(c.name)){
                System.out.println(c.name+": "+c.phnum+", "+c.t);
                return;
            }
        }
        System.out.println("Contact not found.");
    }
    void deleteContact(String nm){
        try {
            FileWriter fr=null;
            for (int i = 0; i < l.size(); i++) {
                if (nm.equals(l.get(i).name)) {
                    l.remove(i);
                    System.out.println("Contact deleted.");
                }
                else if(i==0){
                    fr = new FileWriter("contacts.txt",false);
                    addIntoFile(fr,l.get(i));
                    fr.close();
                }
                else{
                    fr = new FileWriter("contacts.txt",true);
                    addIntoFile(fr,l.get(i));
                    fr.close();
                }
            }
        } catch (Exception e) {}
    }
    void displayContacts(){
        System.out.println("===== ALL CONTACTS =====");
        for(Contact c:l){
            System.out.println(c.name+": "+c.phnum+", "+c.t);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int ch=0;
        System.out.println("===== PHONE BOOK MENU =====");
        System.out.println("1. Add Contact\n2. Search Contact\n3. Delete Contact\n4. Display All Contacts\n5. Exit");
        ContactsMain co = new ContactsMain();
        while(ch>=0 && ch<5){
            System.out.print("Enter your choice: ");
            ch = sc.nextInt();
            sc.nextLine();
            switch(ch) {
                case 1 :
                    System.out.println("Enter name: ");
                    String name = sc.nextLine();
                    System.out.println("Enter Type: ");
                    String type = sc.nextLine();
                    Contact.Type t = Contact.Type.valueOf(type);
                    System.out.println("Enter phone number: ");
                    int pn = sc.nextInt();
                    sc.nextLine();
                    co.addContact(new Contact(name,t,pn));
                    break;
                case 2 :
                    System.out.println("Enter name: ");
                    String se = sc.nextLine();
                    co.searchContact(se);
                    break;
                case 3 :
                    System.out.println("Enter name: ");
                    String de = sc.nextLine();
                    co.deleteContact(de);
                    break;
                case 4 :
                    co.displayContacts();
                    break;
                case 5 :
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice, Exiting...");
            }
        }
    }
}
