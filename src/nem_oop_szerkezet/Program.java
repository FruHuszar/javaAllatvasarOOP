package nem_oop_szerkezet;
public class Program {
    public static void main(String[] args) {
        
        double sertes = 3.5;
        double kecske = 0.5;
        double juh = 1.3;
        
        int sDb,kDb,jDb; 
        int maxPenz = 100;
        int maxDb = 100;
        
        int sMax = (int)((100-kecske-juh)/sertes);
        int kMax = (int)((100-sertes-juh)/kecske);
        int jMax = (int)((100-sertes-kecske)/juh);
        
        for (sDb = 1; sDb < sMax; sDb++) {
            for (kDb = 1; kDb < kMax; kDb++) {
                for (jDb = 1; jDb < jMax; jDb++) {
                    if (sDb+kDb+jDb == maxDb && sDb*sertes + kDb*kecske + jDb*juh==maxPenz){
                        System.out.printf("Ennyi db sertés: %d | kecske: %d | juh:%d\n",sDb,kDb,jDb);}
                }
            }
        }
        
        
    }//main    
}
