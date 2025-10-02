import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

//2.c
public class Cafe {
    private ArrayList<String> coffeeMenu = new ArrayList<>();

    public ArrayList<String> getMenu(){
        return this.coffeeMenu;

    }
    //2.cc
    public void loadMenuData(){
        try {
            File file = new File("data/coffees.txt");
            Scanner scan = new Scanner(file);
        //2.e
            while(scan.hasNextLine()){
                coffeeMenu.add(scan.nextLine());
            }
        } catch(FileNotFoundException e){
            System.out.println("File not found. Check path and filename");

        }


    }

}

