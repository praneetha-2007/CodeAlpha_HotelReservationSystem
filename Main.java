import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception{
        Scanner sc=new Scanner(System.in);
        Hotel hotel=new Hotel();

        while(true){
            System.out.println("\n1.View rooms\n2.Book room\n3.Cancel Booking\n4.Exit");
            System.out.print("Enter your choice: ");
            int ch=sc.nextInt();

            if(ch==1)
                hotel.showRooms();

            else if(ch==2){
                sc.nextLine();
                System.out.print("Name: ");
                String name=sc.nextLine();
                System.out.print("Room No: ");
                int r=sc.nextInt();
                hotel.bookRoom(name, r);
            }

            else if(ch==3){
                System.out.print("Room No: ");
                hotel.cancelBooking(sc.nextInt());
            }
            else{
                sc.close();
                break;
            }

        }
    }
}
