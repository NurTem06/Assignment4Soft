public class Main {
    public static void main(String[] args) {
        BMW bmw = new BMW(new V8());
        bmw.marka();
        Audi audi = new Audi(new V10());
        audi.marka();
        Mercedes mercedes = new Mercedes(new V10());
        mercedes.marka();
        BMW bmw2 = new BMW(new V10());
        bmw2.marka();
    }
}