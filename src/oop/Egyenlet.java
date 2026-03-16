package oop;
public class Egyenlet {
    
    private double sertes = 3.5;
    private double kecske = 0.5;
    private double juh = 4.0/3;

    private int maxPenz = 100;
    private int maxDb = 100;

    public Egyenlet(double sertes, double kecske, double juh, int maxPenz, int maxDb) {
        this.sertes = sertes;
        this.kecske = kecske;
        this.juh = juh;
        this.maxPenz = maxPenz;
        this.maxDb = maxDb;
    }

    public double getSertes() { return sertes; }
    public double getKecske() { return kecske; }
    public double getJuh() { return juh; }
    public int getMaxPenz() { return maxPenz; }
    public int getMaxDb() { return maxDb; }
    
    public boolean vanMegoldas(int sDb, int kDb, int jDb){
        return sDb+kDb+jDb == maxDb && sDb*sertes + kDb*kecske + jDb*juh==maxPenz;
    }
}
