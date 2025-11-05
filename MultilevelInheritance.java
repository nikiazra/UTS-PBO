// Level 1: Pegawai
class Pegawai {
    String nama;
    public Pegawai(String nama) { this.nama = nama; }
    public void tampilkanInfoDasar() { System.out.println("Nama: " + nama); }
    public void bekerja() { System.out.println(nama + " sedang melakukan tugas harian."); }
}

// Level 2: Manajer (Turunan dari Pegawai)
class Manajer extends Pegawai {
    String departemen;
    public Manajer(String nama, String dept) { 
        super(nama); 
        this.departemen = dept;
    }
    public void kelolaTim() { System.out.println("Manajer " + nama + " mengatur tim di " + departemen + "."); }
}

// Level 3: Direktur (Turunan dari Manajer)
class Direktur extends Manajer {
    int saham;
    public Direktur(String nama, String dept, int saham) {
        super(nama, dept);
        this.saham = saham;
    }
    
    public void buatKeputusanStrategis() { 
        System.out.println("Direktur " + nama + " membuat keputusan besar dan memimpin perusahaan."); 
    }
    
    // Override untuk info Direktur yang lengkap
    @Override
    public void tampilkanInfoDasar() {
        super.tampilkanInfoDasar(); // Panggil info dari Pegawai
        System.out.println("Jabatan: Direktur, Kepemilikan Saham: " + saham + "%");
    }
}

public class MultilevelInheritance {
    public static void main(String[] args) {
        Direktur ceo = new Direktur("Pak Wahyanto ", "Eksekutif", 15);
        
        System.out.println("--- Method yang dimiliki Oleh Direktur Pak Wahyanto (semua level) ---");
        
        // 1. Dari class Direktur
        ceo.buatKeputusanStrategis(); 
        
        // 2. Dari class Manajer
        ceo.kelolaTim(); 
        
        // 3. Dari class Pegawai
        ceo.bekerja();
        
        // 4. Info (Override dari Pegawai)
        ceo.tampilkanInfoDasar();
    }
}