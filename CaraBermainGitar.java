// Class Induk
class AlatMusik {
    String nama;
    public AlatMusik(String nama) {
        this.nama = nama;
    }
    
    public void mainkan() {
        System.out.println("Alat musik " + nama + " saat di mainkan menghasilkan suara.");
    }
    
    public void setel() {
        System.out.println(nama + " sedang disetel.ternyata lumayan susah setelnya.");
    }
}

// Class Anak
class Gitar extends AlatMusik {
    int jumlahSenar;
    
    public Gitar(String nama, int jumlahSenar) {
        // Panggil konstruktor induk 
        super(nama); 
        this.jumlahSenar = jumlahSenar;
    }
    
    // Ganti cara mainnya! (Override)
    @Override 
    public void mainkan() {
        System.out.println("Gitar " + nama + " (senar: " + jumlahSenar + ") di-genjreng! Suaranya sangat mantep .");
    }
    
    // Fungsi spesifik Gitar
    public void gantiSenar() {
        System.out.println("Saatnya ganti senar " + nama + ", soalnya senarnya yang lama mau putus.");
    }
}

public class CaraBermainGitar {
    public static void main(String[] args) {
        Gitar akustik = new Gitar("Yamaha", 6);
        
        System.out.println("--- Cara Bermain Gitar ---");
        akustik.mainkan(); // Panggil versi yang di override
        akustik.setel();   // Panggil versi warisan
        akustik.gantiSenar(); // Panggil fungsi spesifik
    }
}
