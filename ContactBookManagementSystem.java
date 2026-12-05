package Projects.Day7;

import java.util.ArrayList;
import java.util.Scanner;

public class ContactBookManagementSystem {
   String name;
   String contact;


   ContactBookManagementSystem(String name,String contact){
       this.name=name;
       this.contact=contact;
   }

     static Scanner sc=new Scanner(System.in);

    static ArrayList<ContactBookManagementSystem>ad=new ArrayList<>();

    void addContact() {
        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter contact number: ");
        String contact = sc.nextLine();

        if (!contact.matches("[0-9]{10}")) {
            System.out.println("Enter a valid 10-digit number!");
            return;
        }

        boolean exists = false;

        for (ContactBookManagementSystem a : ad) {
            if (a.contact.equals(contact)) {
                exists = true;
                break;
            }
        }

        if (exists) {
            System.out.println("Contact number already exists!");
        } else {
            ad.add(new ContactBookManagementSystem(name, contact));
            System.out.println("Contact added successfully!");
        }
    }

    void viewContact(){
         if(ad.isEmpty()){
             System.out.println("No contact found! ");
         }else {
             for(ContactBookManagementSystem a:ad){
                 System.out.println("Name : "+a.name+"\n"+"Contact : "+a.contact);
             }
         }
         System.out.println("============================");

    }
    void searchContact() {
        System.out.println("Enter name :");
        String searchName = sc.nextLine();
        boolean found = false;

        for (ContactBookManagementSystem b : ad) {
            if (b.name.equalsIgnoreCase(searchName)) {
                System.out.println("Name found!");
                System.out.println("Name : " + b.name);
                System.out.println("Contact : " + b.contact);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Name not found");
        }
    }
    void deleteContact() {
        System.out.println("Enter name to delete :");
        String deleteName = sc.nextLine();
        boolean found = false;

        java.util.Iterator<ContactBookManagementSystem> it = ad.iterator();

        while (it.hasNext()) {
            ContactBookManagementSystem a = it.next();

            if (a.name.equalsIgnoreCase(deleteName)) {
                it.remove();
                found = true;
                System.out.println("Contact deleted successfully!");
                break;
            }
        }

        if (!found) {
            System.out.println("Contact not found");
        }
    }

    public static void  main(String[] args) {
         ContactBookManagementSystem a=new ContactBookManagementSystem("","");


        System.out.println("=====CONTACT BOOK=====");

        while (true){
            System.out.println("1.Add Contact");
            System.out.println("2.View All Contacts");
            System.out.println("3.Search Contact");
            System.out.println("4.Delete Contact");
            System.out.println("5.Exit");
            System.out.print("Enter your choice :");
            int choice=sc.nextInt();
            sc.nextLine();
            switch (choice){
                case 1->a.addContact();
                case 2->a.viewContact();
                case 3->a.searchContact();
                case 4->a.deleteContact();
                case 5->{
                    System.out.println("Thank you !");
                        System.exit(0);
                }
            }

        }



    }

}
