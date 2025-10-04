public class Mercedes extends Car{
    public Mercedes(Engine engine) {
        super(engine);
    }
    @Override
    public void marka(){
        System.out.println("Mercedes");
        engine.ustanovidEngine();
    }
}
