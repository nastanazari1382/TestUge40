import java.util.ArrayList;

//2.b
public class Main {
    public static void main(String[] args) {
        //2.g
        Cafe cafe= new Cafe();
        cafe.loadMenuData();
        //2.h
        for (String menu : cafe.getMenu()){
            System.out.println(menu);
        }
    }
}