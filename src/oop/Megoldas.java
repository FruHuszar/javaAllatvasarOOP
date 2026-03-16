package oop;
public class Megoldas {
    int sDb, kDb, jDb;
    
    public Megoldas(int sDb, int kDb, int jDb) {
        this.sDb = sDb;
        this.kDb = kDb;
        this.jDb = jDb;
    }
    
    public int getsDb() { return sDb; }
    public int getkDb() { return kDb; }
    public int getjDb() { return jDb; }
    
    public String Allapot() {
        return "Megoldas{" + "sDb=" + sDb + ", kDb=" + kDb + ", jDb=" + jDb + '}';
    }
}
