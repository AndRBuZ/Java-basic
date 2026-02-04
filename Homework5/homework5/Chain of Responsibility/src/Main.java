public class Main {
    public static void main(String[] args) {
        String request = "conditionB";
        
        Handler handlerA = new HandlerA();
        Handler handlerB = new HandlerB();

        handlerA.setNext(handlerB);

        handlerA.handle(request);
    }
}
