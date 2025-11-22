package OOPs.interfaces;

public class Avanza implements Car, IsMaintenance{
    public void Gas() {
        System.out.println("Vroom");
    }

    public int Wheel() {
        return 4;
    }

    public String getBrand() {
        return "Brand";
    }

    public boolean isMaintenance(){
        return true;
    }

    String Name() {
        return Car.name;
    }
}
