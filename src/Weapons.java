import java.util.ArrayDeque;
import java.util.ArrayList;

public class Weapons {
    private String name;
    private String type;
    private int damage;
    private int manaConsumption;
    private int strength;
    private int maxStrength;
    private int price;

    public Weapons(String name, String type, int damage, int manaConsumption, int maxStrength, int strength, int price) {
        this.name = name;
        this.type = type;
        this.damage = damage;
        this.manaConsumption = manaConsumption;
        this.maxStrength = maxStrength;
        this.strength = strength;
        this.price = price;
    }
    public static ArrayList<Weapons> createWeapon(){
        ArrayList<Weapons> weapons = new ArrayList<>();
        weapons.add(new Weapons("Лук ученика", "Дальний", 5, 0, 25, 25,10));
        weapons.add(new Weapons("Ржавый меч", "Ближний", 5,0,25,25,10));
        weapons.add(new Weapons("Ржавый топор", "Ближний", 6,0,25,25,10));
        weapons.add(new Weapons("Посох ученника", "Дальний" , 7,5,25,25,10));
        weapons.add(new Weapons("Отполированный меч", "Ближний", 10,0,50,50,50));
        weapons.add(new Weapons("Отполированный топор", "Ближний", 12,0,50,50,50));
        weapons.add(new Weapons("Хороший лук", "Дальний", 10,0,0,50,50));
        weapons.add(new Weapons("Посох стажёра", "Дальний", 13,10,50,50,50));
        weapons.add(new Weapons("Заточенный меч", "Ближний", 15,0,75,75,100));
        weapons.add(new Weapons("Заточенный топор", "Ближний", 16,0,75,75,100));
        weapons.add(new Weapons("Отличный лук", "Дальний", 15,0,75,75,100));
        weapons.add(new Weapons("Посох мага", "Дальний", 18,13,75,75,100));
        weapons.add(new Weapons("Большой меч", "Ближний", 20,0,100,100,250));
        weapons.add(new Weapons("Большой топор", "Ближний", 22,0,100,100,250));
        weapons.add(new Weapons("Лук умельца", "Дальний", 20,0,100,100,250));
        weapons.add(new Weapons("Посох мастера", "Дальний", 24,15,100,100,250));
        weapons.add(new Weapons("Экскалибур", "Ближний", 50,0,1000,1000,500));
        weapons.add(new Weapons("Axe", "Ближний", 55,0,1000,1000,500));
        weapons.add(new Weapons("Лук драконоубицы", "Дальний",50 ,0,1000,1000,500));
        weapons.add(new Weapons("Посох истинного мага", "Дальний", 60,20,1000,1000,500));

     return weapons;
    }
    public String getName() {
        return name;
    }
    public int getDamage() {
        return damage;
    }
    public String getType() {
        return type;
    }
    public int getManaConsumption() {
        return manaConsumption;
    }
    public int getStrength() {
        return strength;
    }
    public int getMaxStrength() {
        return maxStrength;
    }
    public void setStrength(int strength) {
        this.strength = strength;
    }
    public void setMaxStrength(int maxStrength) {
        this.maxStrength = maxStrength;
    }
    public void setDamage(int damage) {
        this.damage = damage;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }
}
