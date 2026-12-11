import java.util.ArrayDeque;
import java.util.ArrayList;

public class Weapons {
    private String name;
    private String type;
    private int damage;
    private int manaConsumption;
    private int strength;
    private int maxStrength;

    public Weapons(String name, String type, int damage, int manaConsumption, int maxStrength, int strength) {
        this.name = name;
        this.type = type;
        this.damage = damage;
        this.manaConsumption = manaConsumption;
        this.maxStrength = maxStrength;
        this.strength = strength;
    }
    public static ArrayList<Weapons> createWeapon(){
        ArrayList<Weapons> weapons = new ArrayList<>();
        weapons.add(new Weapons("Лук ученика", "Дальний", 5, 0, 25, 25));
        weapons.add(new Weapons("Ржавый меч");
        weapons.add(new Weapons("Ржавый топор");
        weapons.add(new Weapons("Посох ученника");
        weapons.add(new Weapons("Палка");
        weapons.add(new Weapons();
        weapons.add(new Weapons();
        weapons.add(new Weapons();
        weapons.add(new Weapons();
        weapons.add(new Weapons();
        weapons.add(new Weapons();
        weapons.add(new Weapons();
        weapons.add(new Weapons();
        weapons.add(new Weapons();
        weapons.add(new Weapons();
        weapons.add(new Weapons();
        weapons.add(new Weapons();
        weapons.add(new Weapons();
        weapons.add(new Weapons();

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

}
