import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        try {
            System.out.println("Ввод: ");
            String input = scan.nextLine();
            FileHandler.writeFile(input);

            System.out.println("Вывод: ");
            FileHandler.readFile();
        } catch (MyException e) {
            System.out.println(e.getMessage());
        }
    }
}
