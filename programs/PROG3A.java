abstract class EnergySource {
    private final String id, name;
    protected final double generated;
    EnergySource(String id, String name, double generated) {
        this.id=id; this.name=name; this.generated=generated;
    }
    abstract double efficiency();
    void report() {
        System.out.printf("%s (%s): %.2f kWh, efficiency %.2f%%%n",
            name,id,generated,efficiency());
    }
}
class SolarEnergy extends EnergySource {
    SolarEnergy(String id,String name,double value) { super(id,name,value); }
    double efficiency() { return generated / 5000.0 * 100; }
}
class WindEnergy extends EnergySource {
    WindEnergy(String id,String name,double value) { super(id,name,value); }
    double efficiency() { return generated / 8000.0 * 100; }
}
public class PROG3A {
    public static void main(String[] args) {
        EnergySource[] sources = { new SolarEnergy("S01","Solar",4200),
                                   new WindEnergy("W01","Wind",6400) };
        for (EnergySource source : sources) source.report();
    }
}
