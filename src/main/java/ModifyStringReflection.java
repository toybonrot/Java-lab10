import java.lang.reflect.Field;
import java.util.Scanner;

public class ModifyStringReflection {

    // Метод для зміни значення рядка через рефлексію
    public static void modifyString(String str, String newValue) {
        try {
            // Доступ до приватного поля char[] value
            Field valueField = String.class.getDeclaredField("value");
            valueField.setAccessible(true);

            // Отримуємо поточне значення масиву символів
            char[] value = (char[]) valueField.get(str);

            // Перевірка розміру, щоб не вийти за межі
            int length = Math.min(value.length, newValue.length());

            // Копіюємо нові символи у існуючий масив
            for (int i = 0; i < length; i++) {
                value[i] = newValue.charAt(i);
            }

            // Якщо новий рядок коротший, заповнюємо решту пробілами
            for (int i = length; i < value.length; i++) {
                value[i] = ' ';
            }

        } catch (NoSuchFieldException | IllegalAccessException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Створюємо рядок як літерал
        String literalString = "HelloWorld";
        System.out.println("Рядок-літерал до зміни: " + literalString);

        // Змінюємо рядок літерал
        System.out.print("Введіть нове значення для літералу: ");
        String newLiteralValue = scanner.nextLine();
        modifyString(literalString, newLiteralValue);
        System.out.println("Рядок-літерал після зміни: " + literalString);

        // 2. Створюємо рядок з клавіатури
        System.out.print("Введіть рядок для створення через клавіатуру: ");
        String inputString = scanner.nextLine();
        System.out.println("Рядок з клавіатури до зміни: " + inputString);

        // Змінюємо рядок з клавіатури
        System.out.print("Введіть нове значення для цього рядка: ");
        String newInputValue = scanner.nextLine();
        modifyString(inputString, newInputValue);
        System.out.println("Рядок з клавіатури після зміни: " + inputString);

        scanner.close();
    }
}