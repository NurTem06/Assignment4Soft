public class BMW extends Car {
    public BMW(Engine engine) {
        super(engine);
    }
    @Override
    public void marka(){
        System.out.println("BMW");
        engine.ustanovidEngine();
    }
}
