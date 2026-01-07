public class Passenger implements PassengerInterface {
    //known
    private int noOfSeats;
    private String typeOfCompartment;
    //unknown
    private String bookedId;
    private int price;

    //saying compartment to passenger
    private AcCompartmentInterface ac;
    private NonAcCompartmentInterface nonAc;

    public int getNoOfSeats() {
        return noOfSeats;
    }

    public void setNoOfSeats(int noOfSeats) {
        this.noOfSeats = noOfSeats;
    }

    public String getTypeOfCompartment() {
        return typeOfCompartment;
    }

    public void setTypeOfCompartment(String typeOfCompartment) {
        this.typeOfCompartment = typeOfCompartment;
    }

    public String getBookedId() {
        return bookedId;
    }

    public void setBookedId(String bookedId) {
        this.bookedId = bookedId;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public AcCompartmentInterface getAc() {
        return ac;
    }

    public void setAc(AcCompartmentInterface ac) {
        this.ac = ac;
    }

    public NonAcCompartmentInterface getNonAc() {
        return nonAc;
    }

    public void setNonAc(NonAcCompartmentInterface nonAc) {
        this.nonAc = nonAc;
    }
}