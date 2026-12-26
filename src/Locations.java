import java.util.ArrayList;
import java.util.Random;

public class Locations {
    private String name;
    private int numberLocation;
    private ArrayList<Entity> enemies;
    private static final Random RANDOM = new Random();



    public Locations(String name, int numberLocation) {
        this.name = name;
        this.numberLocation = numberLocation;
        this.enemies = Entity.enemyPool(numberLocation);

    }
    public String getName() {return name;}
    public int getNumberLocation() {return numberLocation;}
    public ArrayList<Entity> getEnemies() {return enemies;}
    public void setEnemies(ArrayList<Entity> enemies) {this.enemies = enemies;}



    public static ArrayList<Locations> createLocation(){
        ArrayList<Locations> locations = new ArrayList<>();
        locations.add(new Locations("Лес", 1));
        locations.add(new Locations("Шахта", 2));
        locations.add(new Locations("Горы", 3));
        locations.add(new Locations("Грибной лес", 4));
        locations.add(new Locations("Замок", 5));
        locations.add(new Locations("Гноздо дракона", 6));
        return locations;

    }
        public ArrayList<Entity> spawnEnemies(int numberLocation){
        ArrayList<Entity> pool = Entity.enemyPool(numberLocation);
        int minEnemies =1;
        int maxEnemies = 4;
        int count = 0;
        if (numberLocation != 6){
             count = RANDOM.nextInt(maxEnemies - minEnemies + 1) + minEnemies;
        }else{
            count =1;
        }
        ArrayList<Entity> spawned = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            spawned.add(pool.get(RANDOM.nextInt(pool.size())).copy());

        }
        return spawned;
    }



}
