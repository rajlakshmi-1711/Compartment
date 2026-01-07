public interface TrainInterface {
    public String getBookedId();
    public void setBookedId(String bookedId);
    public int getPrice();
    public void setPrice(int price);
    public void ticketPrice();
    public void cancelTicket();
    public PassengerInterface getPassenger();
    public void setPassenger(PassengerInterface passenger);
}