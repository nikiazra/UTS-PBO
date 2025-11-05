class AkunBank {
    // 1. private
    private String PIN_RAHASIA = "100607"; 
    
    // 2. protected
    protected double saldo = 1000000.0; 
    
    // 3. public
    public String namaPemilik = "Niki"; 

    private void cekPIN() { 
        System.out.println("-> Cek PIN (private) dilakukan di sini. Akses berhasil di internal.");
    }
    
    protected void cekSaldoDasar() {
        cekPIN(); // Method private masih bisa dipanggil dari method protected di class yang sama
        System.out.println("Saldo Akun (protected): Rp" + saldo);
    }
}

class RekeningTabungan extends AkunBank {
    public void tampilkanDetailAkses() {
        System.out.println("--- Pengaruh Access Modifier pada Subclass ---");
        
        // 1. Akses private
        // System.out.println(PIN_RAHASIA); 
        System.out.println("1. Akses 'private': GAGAL (PIN_RAHASIA tidak bisa diakses langsung).");
        
        // 2. Akses protected
        System.out.println("2. Akses 'protected': BERHASIL (Saldo diakses: Rp" + saldo + ")."); 
        
        // 3. Akses public
        System.out.println("3. Akses 'public': BERHASIL (Nama Pemilik: " + namaPemilik + ")."); 
        
        System.out.println("\n--- Pengujian Method dari Induk ---");
        
        // 1. Method protected
        System.out.print("Method protected: ");
        cekSaldoDasar(); // BERHASIL
        
        // 2. Method private
        // cekPIN(); 
        System.out.println("Method private: GAGAL (cekPIN() tidak bisa dipanggil dari sini).");
    }
}

public class AccessModifier {
    public static void main(String[] args) {
        RekeningTabungan rekening = new RekeningTabungan();
        rekening.tampilkanDetailAkses();
    }
}
