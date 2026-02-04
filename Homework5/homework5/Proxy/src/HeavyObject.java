public class HeavyObject implements SomeObject {

    /**
        Делаем конструктор с задержкой что бы сымитировать что объект тяжелый
     */
    public HeavyObject() throws InterruptedException{
        Thread.sleep(6000);
    }

    @Override
    public String displaySomething() {
        return "Heavy Object loaded";
    }
}
