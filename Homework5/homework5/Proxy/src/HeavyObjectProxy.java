public class HeavyObjectProxy implements SomeObject{
    private SomeObject heavyObj = null;

    @Override
    public String displaySomething() {
        loadHeavyObj();
        return heavyObj.displaySomething();
    }

    private void loadHeavyObj() {
        if(heavyObj == null)  {
            try {
                this.heavyObj = new HeavyObject();
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
