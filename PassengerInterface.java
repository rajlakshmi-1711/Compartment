public interface PassengerInterface {
    public int getNoOfSeats();
    public void setNoOfSeats(int noOfSeats);
    public String getTypeOfCompartment();
    public void setTypeOfCompartment(String typeOfCompartment);
    public String getBookedId();
    public void setBookedId(String bookedId);
    public int getPrice();
    public void setPrice(int price);
    public AcCompartmentInterface getAc();
    public void setAc(AcCompartmentInterface ac);
    public NonAcCompartmentInterface getNonAc();
    public void setNonAc(NonAcCompartmentInterface nonAc);
}