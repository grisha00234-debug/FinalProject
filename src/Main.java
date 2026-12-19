import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Приветствуем вас в игре Палач Дракона ");
        Entity hero = Entity.createHero(scanner);
        System.out.println("Вы выбрали персонажа: " + hero.getName());
        Shop shop = Shop.createShop();
        ArrayList<Locations> location = Locations.createLocation();
        int locIndex = 0;
        while (locIndex < location.size() && hero.getHealth() > 0) {
            Locations loc = location.get(locIndex);
            System.out.println("Приветствую, тебя на локации № " + loc.getNumberLocation() + ":" + loc.getName());
            ArrayList<Entity> entities = loc.getEnemies();
            for (Entity enemy : entities) {
                System.out.println(enemy.getName() + " | HP: " + enemy.getHealth() + " | Урон: " + enemy.getDamage() + " | Скорость: " + enemy.getSpeed());
            }
            while (Entity.hasAliveEnemies(entities)) {
                System.out.println("Действия: 1 - нанести урон, 2 - убежать, 3 - посетить магазин");
                int input = scanner.nextInt();
                switch (input) {
                    case 1: {
                        int damage = hero.getTotalDamage();
                        for (Entity enemy : entities) {
                            if (damage <= 0) break;
                            if (enemy.getHealth() <= 0) continue;
                            if (damage >= enemy.getHealth()) {
                                damage -= enemy.getHealth();
                                enemy.setHealth(0);
                                int reward = enemy.getLevel() * 10;
                                hero.addMoney(reward);
                                System.out.println(enemy.getName() + " убит! Получено золота: " + reward
                                        + " | Всего: " + hero.getMoney());
                            } else {
                                enemy.setHealth(enemy.getHealth() - damage);
                                System.out.println(enemy.getName() + " | осталось HP: " + enemy.getHealth());
                                damage = 0;
                            }
                        }
                        int counterDamage = 0;
                        for (Entity enemy : entities) {
                            if (enemy.getHealth() > 0) {
                                counterDamage += enemy.getDamage();
                            }
                        }
                        if (counterDamage > 0) {
                            hero.setHealth(hero.getHealth() - counterDamage);
                            System.out.println("Враги ответили. Урон по вам: " + counterDamage
                                    + " | Ваше HP: " + hero.getHealth());
                        }
                        break;
                    }
                    case 2: {
                        // Побег возможен, если скорость героя выше скорости каждого врага
                        boolean canEscape = true;
                        Entity fastest = null;
                        for (Entity enemy : entities) {
                            if (enemy.getHealth() <= 0) continue;
                            if (hero.getSpeed() <= enemy.getSpeed()) {
                                canEscape = false;
                                if (fastest == null || enemy.getSpeed() > fastest.getSpeed()) {
                                    fastest = enemy;
                                }
                            }
                        }
                        if (!canEscape) {
                            System.out.println("Не удалось сбежать! " + fastest.getName()
                                    + " быстрее вас (Скорость: " + fastest.getSpeed()
                                    + " против вашей " + hero.getSpeed() + ").");
                            hero.setHealth(0);
                            System.out.println("Вас догнали и убили!");
                            break;
                        }
                        System.out.println("Вы убежали!");
                        loc.setEnemies(loc.spawnEnemies(loc.getNumberLocation()));
                        entities = loc.getEnemies();
                        System.out.println("На локации появляются новые враги:");
                        for (Entity enemy : entities) {

                            System.out.println(enemy.getName() + " | HP: " + enemy.getHealth() + " | Урон: " + enemy.getDamage());
                        }
                        break;
                    }
                    case 3: {
                        shop.open(hero, scanner);
                        break;
                    }
                    default:
                        System.out.println("Неверный выбор, попробуйте снова.");
                        break;
                }
                if (hero.getHealth() <= 0) {
                    System.out.println("Вы проиграли!");
                    break;
                }
            }
            if (hero.getHealth() <= 0) {
                break;
            }
            locIndex++;
            if (locIndex <= 6){
                System.out.println("Все враги в локации побеждены! Переходим дальше...");
            }else {
                System.out.println("Поздравляем! Вы прошли игру");

            }


        }
    }
}
