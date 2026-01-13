public class Deadlock {
    private static final Object lock1 = new Object();
    private static final Object lock2 = new Object();

    private static void methodA() {
        // Захватываем первый монитор
        synchronized (lock1) {
            System.out.println(Thread.currentThread().getName() + " holding lock1");

            // Пытаемся захватить второй
            synchronized (lock2) {
                System.out.println(Thread.currentThread().getName() + " holding lock1 and lock2");
            }
        }
    }

    private static void methodB() {
        // Захватывваем второй монитор
        synchronized (lock2) {
            System.out.println(Thread.currentThread().getName() + " holding lock2");

            // Пытаемся захватить первый
            synchronized (lock1) {
                System.out.println(Thread.currentThread().getName() + " holding lock2 and lock1");
            }
        }
    }

    public static void start() {
        new Thread(Deadlock::methodA).start();
        new Thread(Deadlock::methodB).start();
    }
}
