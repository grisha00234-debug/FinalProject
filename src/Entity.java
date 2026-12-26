import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;


public class Entity {
    private String name;
    private int level;
    private int health;
    private int mana;
    private int damage;
    private int speed;
    private Weapons weapon;
    private int money;

    public Entity(String name, int level, int health, int mana, int damage, int speed) {
        this.name = name;
        this.level = level;
        this.health = health;
        this.mana = mana;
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
        persons.add(new Entity("Человек", 1, 100, 100, 10, 10));
        persons.add(new Entity("Эльф", 1, 125, 125, 10, 15));
        persons.add(new Entity("Орк", 1, 150, 80,15, 7));
        persons.add(new Entity("Тёмный эльф", 1, 80, 150 ,10, 20));
        persons.add(new Entity("Капибара", 1, 75,75 , 7, 99));
        for (int i = 0; i < persons.size(); i++) {
            Entity person = persons.get(i);

            System.out.println("[" + (i + 1) + "] Название персонажа: " + person.getName());
            System.out.println("Здоровье: " + person.getHealth());
            System.out.println("Урон: " + person.getDamage());
            System.out.println("Мана: " + person.getMana());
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
                pool.add(new Entity("Слайм", 1, 5, 0, 5, 1));
                pool.add(new Entity("Гоблин", 2, 5, 0, 10, 2));
                break;
            case 2:
                pool.add(new Entity("Каменный голем", 7, 25, 0, 15, 5));
                pool.add(new Entity("Скелет", 5, 10, 0, 5, 5));
                pool.add(new Entity("Скелет-Лучник", 5, 10, 0, 5, 9));
                break;
            case 3:
                pool.add(new Entity("Виверна", 12, 20, 0, 10, 7));
                pool.add(new Entity("Волк", 10, 15, 0, 5, 4));
                break;
            case 4:
                pool.add(new Entity("Мицелиевый человек", 15, 50, 0, 10, 10));
                pool.add(new Entity("Мицелиевый орк", 15, 75, 0, 15, 10));
                pool.add(new Entity("Мицелиевый эльф", 15, 45, 0, 10, 10));
                pool.add(new Entity("Мицелиевая собака", 15, 15, 0, 5, 10));
                break;
            case 5:
                pool.add(new Entity("Слайм", 1, 5, 0, 5, 1));
                pool.add(new Entity("Гоблин", 2, 5, 0, 10, 2));
                pool.add(new Entity("Каменный голем", 7, 120, 0, 15, 5));
                pool.add(new Entity("Скелет", 5, 30, 0, 5, 5));
                pool.add(new Entity("Скелет-Лучник", 5, 30, 0, 5, 10));
                pool.add(new Entity("Виверна", 12, 50, 0, 10, 7));
                pool.add(new Entity("Волк", 10, 40, 0, 5, 4));
                pool.add(new Entity("Мицелиевый человек", 15, 50, 0, 10, 10));
                pool.add(new Entity("Мицелиевый орк", 15, 75, 0, 17, 10));
                pool.add(new Entity("Мицелиевый эльф", 15, 45, 0, 10, 10));
                pool.add(new Entity("Мицелиевая собака", 15, 15, 0, 5, 10));
                break;

            case 6:
                pool.add(new Entity("ДРАКОН", 50, 300, 0, 25, 100));
                break;
            default:
                pool.add(new Entity("Слайм", 1, 5, 0, 5, 1));
                break;
        }

        return pool;
    }
    public Entity copy(){
        return new Entity(name, level,health,mana,damage,speed);
    }
    public static boolean hasAliveEnemies(ArrayList<Entity> entities){
        for (Entity enemy: entities){
            if (enemy.getHealth() > 0) return true;
        }
        return false;
    }


}
