import java.util.Scanner;

public class robot {
    public void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Здарова user, чё как ===");
        System.out.println("Я знаю только как отвечать на:");
        System.out.println("1. привет");
        System.out.println("2. как дела");
        System.out.println("3. как тебя зовут");
        System.out.println("4. что ты умеешь");
        System.out.println("5. сколько тебе лет");
        System.out.println("6. кто твой создатель");
        System.out.println("7. какая сегодня погода");
        System.out.println("8. что нового");
        System.out.println("9. пока");
        System.out.println("10. спасибо");
        System.out.println("Для выхода напиши 'niga'");

        boolean kakashka = true;

        while (kakashka) {
            System.out.print("Твоя фраза: ");
            String input = scanner.nextLine().toLowerCase();

            if (input.equals("привет")) {
                System.out.println("Робот: Привет, человек!");
            }
            else if (input.equals("как дела")) {
                System.out.println("Робот: Хорошо!");
            }
            else if (input.equals("как тебя зовут")) {
                System.out.println("Робот: Меня зовут Робот МАХ");
            }
            else if (input.equals("что ты умеешь")) {
                System.out.println("Робот: Я умею разговаривать с тобой");
            }
            else if (input.equals("сколько тебе лет")) {
                System.out.println("Робот: Хз, думаю старше чем ты, который пишет такие вопросы роботу");
            }
            else if (input.equals("кто твой создатель")) {
                System.out.println("Лучший программист, вот его github: s0m1k111");
            }
            else if (input.equals("какая сегодня погода")) {
                System.out.println("Робот: Отличная");
            }
            else if (input.equals("что нового")) {
                System.out.println("Робот: Ничего нового");
            }
            else if (input.equals("спасибо")) {
                System.out.println("Робот: Спасибо, в карман не положишь");
            }
            else if (input.equals("ты робот")) {
                System.out.println("Робот: Нет, блин, я человек");
            }
            else if (input.equals("пока")) {
                System.out.println("Робот: Покакаешь дома");
            }
            else if (input.equals("niga")) {
                System.out.println("Робот: Выключаюсь");
                kakashka = false;
            }
            else {
                System.out.println("Робот: Чувачёк! Я же написал, что я умею");
            }
        }
        scanner.close();
    }
}
