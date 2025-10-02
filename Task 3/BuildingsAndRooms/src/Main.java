import java.util.ArrayList;

//3.g
public class Main {
    public static void main(String[] args) {

      Room bedRoom= new Room(3,4);
      Room livingRoom= new Room(5,5);
      Room bathRoom= new Room(2,1);
      Room kitchen= new Room(3,4);
//3.h
        ArrayList<Room> roomList= new ArrayList<>();
        roomList.add(bedRoom);
        roomList.add(livingRoom);
        roomList.add(bathRoom);
        roomList.add(kitchen);
//3.i
        Building building=new Building(roomList, 2);

        countLampsInBuilding(building);
        countWindowsInBuilding(building);
        countRoomsInBuilding(building);
        System.out.println(countLampsInBuilding(building));
        System.out.println(countWindowsInBuilding(building));
        System.out.println(countRoomsInBuilding(building));
        System.out.println(isNormal(building));

        }
//3.j
    public static int countLampsInBuilding(Building building) {
        int totalLamps = 0;
        for (Room room : building.getRooms()) {
            totalLamps += room.getNumberOfLamps();
        }
        return totalLamps;
    }
    public static int countWindowsInBuilding(Building building) {
        int totalWindows = 0;
        for (Room room : building.getRooms()) {
            totalWindows += room.getNumberOfWindows();
        }
        return totalWindows;
    }
   /* public static int countRoomsInBuilding(Building building) {
        int totalRooms = 0;
        for (Room room : building.getRooms()) {
            totalRooms+=1;
        }
        return totalRooms;
    }*/
    // jeg har fandt en måde og forkort det på så den har jeg også skrevt ind.
    public static int countRoomsInBuilding(Building building) {
        return building.getRooms().size();
    }

//3.k
    public static boolean isNormal(Building building){
        return building.getNumberOfFloors()<= countRoomsInBuilding(building);
    }
}


