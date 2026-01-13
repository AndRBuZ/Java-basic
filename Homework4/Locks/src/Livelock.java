public class Livelock {
    private static boolean first = false;
    private static boolean second = false;

    /**
     * Уступаем второму потоку, если он готов.
     * if <code>second == true</code>
     */

    static Runnable task1 = () -> {
        while (true) {
            if (second) {
                Thread.yield();
                System.out.println(Thread.currentThread().getName() + " Уступаю второму");
            } else {
                System.out.println("Changing1");
                first = true;
            }

        }
    };

    /**
     * Уступаем первому потоку, если он готов.
     * if <code>first == true</code>
     */

    static Runnable task2 = () -> {
        while (true) {
            if (first) {
                Thread.yield();
                System.out.println(Thread.currentThread().getName() + " Уступаю первому");
            } else {
                System.out.println("Changing2");
                second = true;
            }

        }
    };

    public static void start() {
        new Thread(task1).start();
        new Thread(task2).start();
    }
}
