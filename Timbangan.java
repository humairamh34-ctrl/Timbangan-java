import java.util.Scanner;

// ==========================================
// 1. SUPERCLASS: TimbanganInduk
// ==========================================
class TimbanganInduk {
    public double hitung(double berat, double tinggi, int jeniskelamin) {
        return 0.0;
    }
    
    public int hitung(int berat, int tinggi, int jeniskelamin) {
        return 0;
    }
    
    public void hasil() {
        System.out.println("Menampilkan hasil.");
    }
}

// ==========================================
// 2. SUBCLASS: TimbanganDigital
// ==========================================
class TimbanganDigital extends TimbanganInduk {
    public double berat;
    public double tinggi;
    public double hasil;

    @Override
    public double hitung(double berat, double tinggi, int jeniskelamin) {
        this.berat = berat;
        this.tinggi = tinggi;
        
        // Rumus Broca: Perempuan (0) dikurangi 15%, Laki-laki (1) dikurangi 10%
        if (jeniskelamin == 1) {
            this.hasil = (tinggi - 100) - ((tinggi - 100) * 0.10);
        } else {
            this.hasil = (tinggi - 100) - ((tinggi - 100) * 0.15);
        }
        return this.hasil;
    }

    @Override
    public void hasil() {
        System.out.println("***Hasil Timbangan Kamu***");
        System.out.println("Tinggi : " + this.tinggi + " cm");
        System.out.println("berat : " + this.berat + " kg");
        System.out.println("Berat badan ideal kamu yaitu : " + this.hasil + " kg");
    }

    public double getTinggi() {
        return this.tinggi;
    }

    public double getBerat() {
        return this.berat;
    }

    public void cekGolongan() {
        double selisih = this.berat - this.hasil;
        // Toleransi normal berkisar antara -5 kg sampai +5 kg dari berat ideal
        if (selisih >= -5 && selisih <= 5) {
            System.out.println("Kamu termasuk normal bestie");
        } else if (selisih > 5) {
            System.out.println("Kamu termasuk kelebihan berat badan bestie");
        } else {
            System.out.println("Kamu termasuk kekurangan berat badan bestie");
        }
    }
}

// ==========================================
// 3. SUBCLASS: TimbanganAnalog
// ==========================================
class TimbanganAnalog extends TimbanganInduk {
    public int berat;
    public int tinggi;
    public int hasil;

    @Override
    public int hitung(int berat, int tinggi, int jeniskelamin) {
        this.berat = berat;
        this.tinggi = tinggi;
        
        if (jeniskelamin == 1) {
            this.hasil = (int) ((tinggi - 100) - ((tinggi - 100) * 0.10));
        } else {
            this.hasil = (int) ((tinggi - 100) - ((tinggi - 100) * 0.15));
        }
        return this.hasil;
    }

    @Override
    public void hasil() {
        System.out.println("***Hasil Timbangan Kamu***");
        System.out.println("Tinggi : " + this.tinggi + " cm");
        System.out.println("berat : " + this.berat + " kg");
        System.out.println("Berat badan ideal kamu yaitu : " + this.hasil + " kg");
    }

    public int getTinggi() {
        return this.tinggi;
    }

    public int getBerat() {
        return this.berat;
    }
}

// ==========================================
// 4. MAIN CLASS (Nama File: Timbangan.java)
// ==========================================
public class Timbangan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("*** Ideal kah kamu?... yuk nimbang dulu... ***");
        System.out.println("Pilih : 1. Timbangan Digital      2. Timbangan Analog");
        System.out.print("Masukkan pilihan : ");
        int pilihan = input.nextInt();
        
        if (pilihan == 1) {
            System.out.println("--- Timbangan Digital ---");
            System.out.println(" Perempuan   Laki-laki");
            System.out.print("Masukkan jenis kelamin kamu : ");
            int jk = input.nextInt();
            
            System.out.print("Masukkan berat badan kamu, misal 60.7 : ");
            double berat = input.nextDouble();
            
            System.out.print("Masukkan tinggi badan kamu, misal 179.8 : ");
            double tinggi = input.nextDouble();
            
            TimbanganDigital td = new TimbanganDigital();
            td.hitung(berat, tinggi, jk);
            td.hasil();
            td.cekGolongan();
            
        } else if (pilihan == 2) {
            System.out.println("--- Timbangan Analog ---");
            System.out.println(" Perempuan   Laki-laki");
            System.out.print("Masukkan jenis kelamin kamu : ");
            int jk = input.nextInt();
            
            System.out.print("Masukkan berat badan kamu, misal 60 : ");
            int berat = input.nextInt();
            
            System.out.print("Masukkan tinggi badan kamu, misal 179 : ");
            int tinggi = input.nextInt();
            
            TimbanganAnalog ta = new TimbanganAnalog();
            ta.hitung(berat, tinggi, jk);
            ta.hasil();
            System.out.println("Kamu termasuk normal bestie");
            
        } else {
            System.out.println("Pilihan tidak tersedia!");
        }
        
        input.close();
    }
}
