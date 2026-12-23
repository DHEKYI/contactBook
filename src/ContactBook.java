import java.util.HashMap;
import java.util.Scanner;

public class ContactBook {
    public static void main(String[] args){

        HashMap<String, String> contact = new HashMap<>();
        contact.put("maya","43435");
        contact.put("nina", "49544") ;
        Scanner scanner = new Scanner(System.in);

        int choice =0;
        while( choice !=5) {
            System.out.println("choose the number from 1 add, 2search, 3delete, 4list and 5exit");
            choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                System.out.println("name");
                String name =  scanner.nextLine();
                System.out.println("number");
                String number = scanner.nextLine();
                contact.put(name, number);
                System.out.println("saved");



            } else if( choice ==2){
                System.out.println("which name? ");
                String name= scanner.nextLine();
                if(contact.containsKey(name)){
                    System.out.println(contact.get(name));
                } else{
                    System.out.println("not found");
                }
            } else if(choice ==3){
                System.out.println("which name to remove? ");
                String whichName = scanner.nextLine();
                if(contact.containsKey(whichName)){
                    contact.remove(whichName);
                    System.out.println("removed");
                } else{
                    System.out.println("not found");
                }

            } else if(choice ==4){
                if(contact.isEmpty()){
                    System.out.println("no list yet");
                } else{
                for(String list : contact.keySet()) {
                    System.out.println(list + ": " + contact.get(list));
                }

                }

            }


        }
    }

}
