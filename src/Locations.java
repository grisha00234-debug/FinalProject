import java.util.ArrayList;
import java.util.Random;

public class Locations {
    private String name;
    private int numberLocation;
    private ArrayList<Entity> enemies;


    public Locations(String name, int numberLocation) {
        this.name = name;
        this.numberLocation = numberLocation;
        this.enemies = Entity.createEnemy(numberLocation);

    }
    public String getName() {return name;}
    public int getNumberLocation() {return numberLocation;}
    public ArrayList<Entity> getEnemies() {return enemies;}
    public void setEnemies(ArrayList<Entity> enemies) {this.enemies = enemies;}

    public static Locations createLocation(){
        ArrayList<Locations> locations = new ArrayList<>();
        locations.add(new Locations("Лес", 1));
        locations.add(new Locations("Шахта", 2));
        locations.add(new Locations("Горы", 3));
        locations.add(new Locations("Грибной лес", 4));
        locations.add(new Locations("Замок", 5));

        Random random = new Random();

    }



}
