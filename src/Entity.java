import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Random;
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
    private int money;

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
    public int getMoney() {
        return money;
    }
    public void setMoney(int money) {
        this.money = money;
    }

    public void addMoney(int amount){
        this.money += amount;
    }
    public int getTotalDamage(){
        int total = damage ;
        if(weapon != null){
            total += weapon.getDamage();
        }
        return total;
    }
    public static Entity createHero(Scanner scanner){
        ArrayList<Entity> persons = new ArrayList<>();
        int choice = 0;
        persons.add(new Entity("Человек", 1, 0, 10, 10, 10, 6, 10, 10));
        persons.add(new Entity("Эльф", 1, 0, 10, 80, 15, 5, 5, 12));
        persons.add(new Entity("Орк", 1, 0, 10,125, 5, 10, 8, 6));
        persons.add(new Entity("Тёмный эльф", 1, 0, 10 ,85, 20, 5, 7, 13));
        persons.add(new Entity("Капибара", 1, 0, 15, 75, 10, 3, 5, 15));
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
    public static ArrayList<Entity> enemyPool(int numberLocation){
        ArrayList<Entity> pool = new ArrayList<>();
        switch (numberLocation) {
            case 1:
                pool.add(new Entity("Слайм", 1, 0, 0, 20, 0, 2, 7, 1));
                pool.add(new Entity("Гоблин", 2, 0, 0, 10, 0, 3, 5, 2));
                break;
            case 2:
                pool.add(new Entity("Каменный голем", 7, 0, 0, 120, 0, 10, 15, 1));
                pool.add(new Entity("Скелет", 5, 0, 0, 30, 0, 3, 10, 3));
                pool.add(new Entity("Скелет-Лучник", 5, 0, 0, 30, 0, 3, 12, 4));
                break;
            case 3:
                pool.add(new Entity("Виверна", 12, 0, 0, 50, 0, 5, 17, 5));
                pool.add(new Entity("Волк", 10, 0, 0, 40, 0, 2, 10, 4));
                break;
            case 4:
                pool.add(new Entity("Мицелиевый человек", 15, 0, 0, 50, 0, 5, 20, 5));
                pool.add(new Entity("Мицелиевый орк", 15, 0, 0, 75, 0, 7, 45, 3));
                pool.add(new Entity("Мицелиевый эльф", 15, 0, 0, 45, 0, 7, 30, 6));
                pool.add(new Entity("Мицелиевая собака", 15, 0, 0, 30, 0, 3, 20, 6));
                break;
            case 5:
                pool.add(new Entity("Слайм", 1, 0, 0, 20, 0, 2, 7, 1));
                pool.add(new Entity("Гоблин", 2, 0, 0, 10, 0, 3, 5, 2));
                pool.add(new Entity("Каменный голем", 7, 0, 0, 120, 0, 10, 15, 1));
                pool.add(new Entity("Скелет", 5, 0, 0, 30, 0, 3, 10, 3));
                pool.add(new Entity("Скелет-Лучник", 5, 0, 0, 30, 0, 3, 12, 4));
                pool.add(new Entity("Виверна", 12, 0, 0, 50, 0, 5, 17, 5));
                pool.add(new Entity("Волк", 10, 0, 0, 40, 0, 2, 10, 4));
                pool.add(new Entity("Мицелиевый человек", 15, 0, 0, 50, 0, 5, 20, 5));
                pool.add(new Entity("Мицелиевый орк", 15, 0, 0, 75, 0, 7, 45, 3));
                pool.add(new Entity("Мицелиевый эльф", 15, 0, 0, 45, 0, 7, 30, 6));
                pool.add(new Entity("Мицелиевая собака", 15, 0, 0, 30, 0, 3, 20, 6));
                break;

            case 6:
                pool.add(new Entity("ДРАКОН", 50, 0, 0, 30, 500, 10, 50, 100));
            default:
                pool.add(new Entity("Слайм", 1, 0, 0, 20, 0, 2, 7, 1));
                break;
        }

        return pool;
    }
    public Entity copy(){
        return new Entity(name, level,experience,maxExperience,health,mana,armor,damage,speed);
    }
    public static boolean hasAliveEnemies(ArrayList<Entity> entities){
        for (Entity enemy: entities){
            if (enemy.getHealth() > 0) return true;
        }
        return false;
    }


}
