public class PROG3A {
    static void showStudentDetails() {
        System.out.println("Student: Gaganaa Shree Rajesh | USN: 1WA25CS086");
        System.out.println("GitHub: https://github.com/Gaganaashreerajesh/OOPS\n");
    }
    static abstract class EnergySource {
        private final String id, name;
        protected final double generated;
        EnergySource(String id, String name, double generated) {
            this.id=id; this.name=name; this.generated=generated;
        }
        abstract double efficiency();
        void report() {
            System.out.printf("%s [%s] generated %.2f kWh (efficiency: %.2f%%)%n",
                name,id,generated,efficiency());
        }
    }
    static class SolarEnergy extends EnergySource {
        SolarEnergy(String id,String name,double value) { super(id,name,value); }
        double efficiency() { return generated / 5200.0 * 100; }
    }
    static class WindEnergy extends EnergySource {
        WindEnergy(String id,String name,double value) { super(id,name,value); }
        double efficiency() { return generated / 8200.0 * 100; }
    }
    public static void main(String[] args) {
        showStudentDetails();
        EnergySource[] sources = { new SolarEnergy("SOL-02","Solar Plant",4350),
                                   new WindEnergy("WND-04","Wind Farm",6750) };
        System.out.println("--- Renewable Energy Report ---");
        for (EnergySource source : sources) source.report();
    }
}
