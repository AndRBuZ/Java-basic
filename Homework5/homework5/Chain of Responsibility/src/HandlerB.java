import com.sun.net.httpserver.Request;

public class HandlerB implements Handler {
    private Handler next;

    @Override
    public void setNext(Handler handler) {
        this.next = handler;
    }

    @Override
    public void handle(String request) {
        if (request.equals("conditionB")) {
            System.out.println("HandlerB processed the request");
        } else if (next != null) {
            next.handle(request);
        }
    }
}
