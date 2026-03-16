package nem_oop_szerkezet;
public class ProgramKijavitott {
    public static void main(String[] args) {
        
        //osszdb és jodb kiírása
        //kecskéből max 98-sertésdb lehet, nem lehet 200
        //juhDb hármasával jó csak
        //1 millió futásból 53k lett 
        //Hiba: Juh 4/3 (1 és harmad) az ára nem 1.3 
        
        double sertes = 3.5;
        double kecske = 0.5;
        double juh = 4.0/3;
        
        int sDb,kDb,jDb; 
        
        int maxPenz = 100;
        int maxDb = 100;
        
        int sMax = (int)((100-kecske-juh)/sertes);
        int kMax = 98;
        int jMax = (int)((100-sertes-kecske)/juh);
        
        int osszDb = 0;
        int joDb = 0;
        
        for (sDb = 1; sDb < sMax; sDb++) {
            for (kDb = 1; kDb < kMax-sDb; kDb++) {
                for (jDb = 3; jDb < jMax; jDb+=3) {
                    if (sDb+kDb+jDb == maxDb && sDb*sertes + kDb*kecske + jDb*juh==maxPenz){
                        System.out.printf("Ennyi db sertés: %d | kecske: %d | juh:%d\n",sDb,kDb,jDb);
                        joDb++;}
                    osszDb++;
                }
            }
        }
        
        System.out.printf("\nÖsszes futás: %d\nJó darab: %d\n",osszDb, joDb);
        
    }//main    
}
