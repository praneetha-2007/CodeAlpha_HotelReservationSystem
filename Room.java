public class Room{
    int roomNo;
    String type;
    int price;
    boolean available=true;

    Room(int roomNo,String type,int price){
        this.roomNo=roomNo;
        this.type=type;
        this.price=price;
    }
}