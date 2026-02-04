public class Main {
    public static void main(String[] args) {
        PC myPC = new GPUDecorator(new DiskDecorator(new BasePC()));
        System.out.println(myPC.showComponentsAndCost());
    }
}
