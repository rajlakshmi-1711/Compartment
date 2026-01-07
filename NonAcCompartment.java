public class NonAcCompartment extends Train implements NonAcCompartmentInterface {
    //known
    //    private String bookedId;
    //    private int price;

    //saying passenger
    //    private Passenger passenger;

    //constructor
    public NonAcCompartment(String bookedId,int price,PassengerInterface passenger){
        this.setBookedId(bookedId);
        this.setPrice(price);
        this.setPassenger(passenger);
    }

    //    public String getBookedId() {
    //        return bookedId;
//    }
//
//    public void setBookedId(String bookedId) {
//        this.bookedId = bookedId;
//    }
//
//    public int getPrice() {
//        return price;
//    }
//
//    public void setPrice(int price) {
//        this.price = price;
//    }


    //method1
//    public void ticketPrice(){
//        this.price=this.price*this.passenger.getNoOfSeats();
//        System.out.println("The ticket price is:");
//        System.out.println(this.price);
//    }

    //method2
//    public void cancelTicket(){
//        System.out.println("This ticket is cancelled");
//    }
//
//    public Passenger getPassenger() {
//        return passenger;
//    }
//
//    public void setPassenger(Passenger passenger) {
//        this.passenger = passenger;
//    }
}