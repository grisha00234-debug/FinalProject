import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Shop {
    private static final int POTION_PRICE = 30;
    private static final int POTION_HEAL = 25;
    private static final int POTION_MANA = 30;
    private static final int POTION_SPEED = 10;
    private static final int POTION_PRICE2 = 100;

    private String name;
    private ArrayList<Weapons> weapons;
    private ArrayList<Weapons> soldWeapons;

    public Shop(String name, ArrayList<Weapons> weapons) {
        this.name = name;
        this.weapons = weapons;
        this.soldWeapons = new ArrayList<>();
    }

    public static Shop createShop() {
        return new Shop("Магазин", Weapons.createWeapon());
    }

    public void open(Entity hero, Scanner scanner) {
        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("=== " + name + " ===");
            System.out.println("Ваше золото: " + hero.getMoney());
            System.out.println("Ваше HP: " + hero.getHealth());
            System.out.println("Ваша Мана: " + hero.getMana());
            if (hero.getWeapon() != null) {
                System.out.println("Экипировано: " + hero.getWeapon().getName()
                        + " (+" + hero.getWeapon().getDamage() + " урона)");
            } else {
                System.out.println("Экипировано: нет оружия");
            }
            System.out.println("1 - купить оружие");
            System.out.println("2 - купить зелье лечения (+" + POTION_HEAL + " HP за " + POTION_PRICE + " золота)");
            System.out.println("3 - купить зелье маны (+" + POTION_MANA + " маны за " + POTION_PRICE + " золота)");
            System.out.println("4 - купить зелье скорости (+" + POTION_SPEED + " маны за " + POTION_PRICE2 + " золота)");
            System.out.println("5 - выйти");
            System.out.print("Ваш выбор: ");

            int input = readInt(scanner);
            switch (input) {
                case 1:
                    buyWeapon(hero, scanner);
                    break;
                case 2:
                    buyPotionH(hero);
                    break;
                case 3:
                    buyPotionM(hero);
                    break;
                case 4:
                    buyPotionS(hero);
                    break;
                case 5:
                    System.out.println("До встречи!");
                    running = false;
                    break;
                default:
                    System.out.println("Неверный выбор, попробуйте снова.");
                    break;
            }
        }
    }

    private void buyWeapon(Entity hero, Scanner scanner) {
        ArrayList<Weapons> available = new ArrayList<>();
        for (Weapons weapon : weapons) {
            if (!soldWeapons.contains(weapon)) {
                available.add(weapon);
            }
        }
        if (available.isEmpty()) {
            System.out.println("Всё оружие распродано.");
            return;
        }
        for (int i = 0; i < available.size(); i++) {
            Weapons weapon = available.get(i);
            System.out.println("[" + (i + 1) + "] " + weapon.getName()
                    + " (" + weapon.getType() + ")"
                    + " | Урон: +" + weapon.getDamage()
                    + " | Цена: " + weapon.getPrice());
        }
        System.out.print("Номер оружия (0 - отмена): ");
        int choice = readInt(scanner);
        if (choice == 0) {
            System.out.println("Покупка отменена.");
            return;
        }
        if (choice < 1 || choice > available.size()) {
            System.out.println("Некорректный номер оружия.");
            return;
        }
        Weapons chosen = available.get(choice - 1);
        if (hero.getMoney() < chosen.getPrice()) {
            System.out.println("Недостаточно золота! Нужно " + chosen.getPrice()
                    + ", а у вас " + hero.getMoney() + ".");
            return;
        }
        hero.setMoney(hero.getMoney() - chosen.getPrice());
        hero.setWeapon(chosen);
        soldWeapons.add(chosen);
        System.out.println("Вы купили: " + chosen.getName()
                + " | Осталось золота: " + hero.getMoney());
    }
    private void buyPotionH(Entity hero) {
        if (hero.getMoney() < POTION_PRICE) {
            System.out.println("Недостаточно золота! Нужно " + POTION_PRICE
                    + ", а у вас " + hero.getMoney() + ".");
            return;
        }
        hero.setMoney(hero.getMoney() - POTION_PRICE);
        hero.setHealth(hero.getHealth() + POTION_HEAL);
        System.out.println("Вы выпили зелье. HP: " + hero.getHealth()
                + " | Осталось золота: " + hero.getMoney());
    }
    private void buyPotionM(Entity hero) {
        if (hero.getMoney() < POTION_PRICE) {
            System.out.println("Недостаточно золота! Нужно " + POTION_PRICE
                    + ", а у вас " + hero.getMoney() + ".");
            return;
        }
        hero.setMoney(hero.getMoney() - POTION_PRICE);
        hero.setMana(hero.getMana() + POTION_MANA);
        System.out.println("Вы выпили зелье. Мана: " + hero.getMana()
                + " | Осталось золота: " + hero.getMoney());
    }
    private void buyPotionS(Entity hero) {
        if (hero.getMoney() < POTION_PRICE2) {
            System.out.println("Недостаточно золота! Нужно " + POTION_PRICE2
                    + ", а у вас " + hero.getMoney() + ".");
            return;
        }
        hero.setMoney(hero.getMoney() - POTION_PRICE2);
        hero.setSpeed(hero.getSpeed() + POTION_SPEED);
        System.out.println("Вы выпили зелье. Скорость: " + hero.getSpeed()
                + " | Осталось золота: " + hero.getMoney());
    }

    private int readInt(Scanner scanner) {
        while (true) {
            try {
                int value = scanner.nextInt();
                scanner.nextLine();
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Ошибка! Нужно ввести целое число");
                scanner.nextLine();
            }
        }
    }
}
