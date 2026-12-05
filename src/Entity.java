import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Entity {
    private String name;
    private int level;
    private int experience;
    private int maxExperience;
    private int health;
    private int mana;
    private int armor;
    private int damage;
    private int speed;
    private Weapons weapon;

    public Entity(String name, int level, int experience, int maxExperience, int health, int mana, int armor, int damage, int speed) {
        this.name = name;
        this.level = level;
        this.experience = experience;
        this.maxExperience = maxExperience;
        this.health = health;
        this.mana = mana;
        this.armor = armor;
        this.damage = damage;
        this.speed = speed;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getLevel() {
        return level;
    }
    public void setLevel(int level) {
        this.level = level;
    }
    public int getExperience() {
        return experience;
    }
    public void setExperience(int experience) {
        this.experience = experience;
    }
    public int getMaxExperience() {
        return maxExperience;
    }
    public void setMaxExperience(int maxExperience) {
        this.maxExperience = maxExperience;
    }
    public int getHealth() {
        return health;
    }
    public void setHealth(int health) {
        this.health = health;
    }
    public int getMana() {
        return mana;
    }
    public void setMana(int mana) {
        this.mana = mana;
    }
    public int getArmor() {
        return armor;
    }
    public void setArmor(int armor) {
        this.armor = armor;
    }
    public int getDamage() {
        return damage;
    }
    public void setDamage(int damage) {
        this.damage = damage;
    }
    public int getSpeed() {
        return speed;
    }
    public void setSpeed(int speed) {
        this.speed = speed;
    }
    public Weapons getWeapon() {
        return weapon;
    }
    public void setWeapon(Weapons weapon) {
        this.weapon = weapon;
    }
    public static Entity createHero(Scanner scanner){
        ArrayList<Entity> persons = new ArrayList<>();
        int choice = 0;
        persons.add(new Entity("Эльф", 1, 0, 10, 80, 15, 5, 5, 12));
        persons.add(new Entity("Орк", 1, 0, 10,125, 5, 10, 8, 7));
        for (int i = 0; i < persons.size(); i++) {
            Entity person = persons.get(i);

            System.out.println("[" + (i + 1) + "] Название персонажа: " + person.getName());
            System.out.println("Здоровье: " + person.getHealth());
            System.out.println("Броня: " + person.getArmor());
            System.out.println("Урон: " + person.getDamage());
            System.out.println("Мана: " + person.getMana());
            System.out.println("Уровень: " + person.getLevel());
            System.out.println("Защита: " + person.getArmor());
            System.out.println("Скорость передвижения: " + person.getSpeed());
        }
        System.out.print("Выберите номер персонажа: ");
        boolean valid = false;
        while (!valid){
            try {
                 choice = scanner.nextInt();
                valid = true;
            }catch (InputMismatchException e ){
                System.out.println("Ошибка! Нужно ввести целое число");
                scanner.nextLine();
            }
        }


        if(choice < 1 || choice > persons.size()){
            System.out.println("Некоректный выбор, выбран персонаж по умолчанию");
            return persons.get(0);
        }
        return persons.get(choice -1 );
    }
    public static Entity createEnemy(int numberLocation){
        ArrayList<Entity> enemiesForLocation1 = new ArrayList<>();

    }
}
