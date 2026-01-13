import java.io.*;
import java.util.*;

public class Hotel {
    ArrayList<Room> rooms = new ArrayList<>();

    Hotel() {
        rooms.add(new Room(101, "Standard",1000));
        rooms.add(new Room(102, "Deluxe",2000));
        rooms.add(new Room(103, "Suite",3000));
    }

    void showRooms() {
        for (Room r : rooms)
            if (r.available)
                System.out.println(r.roomNo + " - " + r.type + " - Rs" + r.price);
    }

    void bookRoom(String name, int roomNo) {
        try{
            for (Room r : rooms) {
                if (r.roomNo == roomNo && r.available) {
                    r.available = false;
                    System.out.println("\nRoom Type: "+r.type);
                    System.out.println("Amount: Rs"+r.price);
                    System.out.println("Payment Successful!");

                    FileWriter fw = new FileWriter("bookings.txt", true);
                    fw.write(name + "," + r.roomNo + "," + r.type + ",Rs"+ r.price);
                    fw.write(System.lineSeparator());
                    fw.close();
                    return;
                }
            }
            System.out.println("Room not available");
        } catch(Exception e){
            System.out.println("Error while booking");
        }
    }

    void cancelBooking(int roomNo) throws Exception {
        File file = new File("bookings.txt");
        File temp = new File("temp.txt");

        BufferedReader br = new BufferedReader(new FileReader(file));
        FileWriter fw = new FileWriter(temp);

        String line;
        while ((line = br.readLine()) != null) {
            if (!line.endsWith("," + roomNo))
                fw.write(line + "\n");
        }

        br.close();
        fw.close();

        file.delete();
        temp.renameTo(file);

        for (Room r : rooms)
            if (r.roomNo == roomNo)
                r.available = true;

        System.out.println("Booking Cancelled");
    }
}
