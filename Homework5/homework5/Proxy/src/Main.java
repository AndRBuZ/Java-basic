public class Main {
    public static void main(String[] args) {
        long startTime;
        long endTime;
        SomeObject newObj = new HeavyObjectProxy();

        startTime = System.currentTimeMillis();
        System.out.println(newObj.displaySomething());
        endTime = System.currentTimeMillis();
        System.out.println(endTime - startTime + "ms");

        startTime = System.currentTimeMillis();
        System.out.println(newObj.displaySomething());
        endTime = System.currentTimeMillis();
        System.out.println(endTime - startTime + "ms");
    }
}
