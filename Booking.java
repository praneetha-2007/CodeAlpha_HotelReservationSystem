public class Booking {
    String customer;
    int roomNo;

    Booking(String customer,int roomNo){
        this.customer=customer;
        this.roomNo=roomNo;
    }

    public String toString(){
        return customer + "," + roomNo;
    }
}
