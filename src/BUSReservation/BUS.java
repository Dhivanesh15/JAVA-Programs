package BUSReservation;

public class BUS {
  private  int busNo;
    private boolean ac;
    private int capacity;

    public BUS(int busNo, boolean ac, int capacity) {
        this.busNo = busNo;
        this.ac = ac;
        this.capacity = capacity;
    }

    public int getBusNo() {
        return busNo;
    }

    public void setBusNo(int busNo) {
        this.busNo = busNo;
    }

    public boolean isAc() {
        return ac;
    }

    public void setAc(boolean ac) {
        this.ac = ac;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public void displayBus(){
        System.out.println("Bus.no : " + getBusNo() + " , Ac : " + isAc() + " ,Capacity : " + getCapacity());
    }

}
