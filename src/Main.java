import java.util.Scanner;

public class Main {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Приветствуем вас в игре ... ");
        Entity hero = Entity.createHero(scanner);
        System.out.println("Вы выбрали персонажа: " + hero.getName());
    }
}
