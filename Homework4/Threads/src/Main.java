import java.util.concurrent.Semaphore;

public class Main {
    public static void main(String[] args) {
        Semaphore sem1 = new Semaphore(1);
        Semaphore sem2 = new Semaphore(0);

        Runnable task1 = () -> {
            while (true) {
                try {
                    sem1.acquire(); // decreased permits by 1 (from 1 to 0)
                    System.out.println(1);
                    System.out.println(Thread.currentThread().getName()); // Для понимания в каком потоке находимся
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                } finally {
                    sem2.release(); // increased permits by 1 (from 0 to 1)
                }
            }
        };

        Runnable task2 = () -> {
            while (true) {
                try {
                    sem2.acquire();
                    System.out.println(2);
                    System.out.println(Thread.currentThread().getName());
                    System.out.println("---------"); // Разделитель для удобства
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                } finally {
                    sem1.release();
                }
            }
        };

        new Thread(task1).start();
        new Thread(task2).start();
    }
}