//3.a

public class Room {
    private int numberOfLamps;
    private int numberOfWindows;

    //3.b
    Room(int lamps, int windows){
        this.numberOfLamps= lamps;
        this.numberOfWindows= windows;
    }
    //3.c
    public int getNumberOfLamps() {
        return numberOfLamps;
    }

    public int getNumberOfWindows() {
        return numberOfWindows;
    }

    public void setNumberOfLamps(int numberOfLamps) {
        this.numberOfLamps = numberOfLamps;
    }

    public void setNumberOfWindows(int numberOfWindows) {
        this.numberOfWindows = numberOfWindows;
    }
}
