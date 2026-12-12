public class room {
    private int roomNo;
    private roomType type;


    public room(int roomNo, roomType type)
    {
        this.roomNo = roomNo;
        this.type = type;
    }
    public int getRoomNumber() {return roomNo; }
    public roomType getType() {return type; }
    public double getPrice() {return type.getPricePerNight(); }


    @Override

    public String toString()
    {
        return "Room " + roomNo + " [" + type + "] - Rs." + getPrice() + "/night";
    }

}
