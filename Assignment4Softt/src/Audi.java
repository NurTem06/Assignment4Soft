public class Audi extends Car{
    public Audi(Engine engine) {
        super(engine);
    }
    @Override
    public void marka(){
        System.out.println("Audi");
        engine.ustanovidEngine();
    }
}
