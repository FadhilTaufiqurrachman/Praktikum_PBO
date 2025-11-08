package UTS_SIRAMPASIEN06;
import java.text.ParseException;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main06 {
    static int pilihan;
    static String tanggal;
    static Scanner sc = new Scanner(System.in);
    static SimpleDateFormat formatterDate = new SimpleDateFormat("dd/MM/yyyy");
    static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    static List<Pasien06> daftarPasien = new ArrayList<>();
    static List<Dokter06> daftarDokter = new ArrayList<>();

    static void tampilkanMenu() {
        System.out.println("Menu Program :");
        System.out.println("1. Tambah Pasien");
        System.out.println("2. Update Data Pasien");
        System.out.println("3. Tampilkan Daftar Pasien");
        System.out.println("4. Tambah Dokter");
        System.out.println("5. Update Data Dokter");
        System.out.println("6. Tampilkan Daftar Dokter");
        System.out.println("7. Tambah Riwayat Pemeriksaan (Rekam Medik) Pasien");
        System.out.println("8. Tampilkan Riwayat Pemeriksaan (Rekam Medik) Pasien");
        System.out.println("9. Selesai");

        System.out.print("Pilih Menu Nomor ? ");
        pilihan = sc.nextInt();
        sc.nextLine();
        System.out.println();
    }

    static void inputTanggal() {
        System.out.print("Masukkan Tanggal(dd/MM/yyyy) : ");    
        tanggal = sc.nextLine();
    }

    static void inisialisasiDataAwal() {
        Dokter06 d1 = new Dokter06(1, "Dr. Budi Santoso", true, "Jl. Anggrek 1", "081111", "Umum");
        Dokter06 d2 = new Dokter06(2, "Dr. Sinta Dewi", false, "Jl. Melati 2", "081222", "Gigi");
        daftarDokter.add(d1);
        daftarDokter.add(d2);
        
        Pasien06 p1 = new Pasien06(101, "Ahmad Yani", true, "Jl. Mawar 3", "081333");
        Pasien06 p2 = new Pasien06(102, "Citra Kirana", false, "Jl. Dahlia 4", "081444");
        Pasien06 p3 = new Pasien06(103, "Dian Pratama", false, "Jl. Kenanga 5", "081555");
        daftarPasien.add(p1);
        daftarPasien.add(p2);
        daftarPasien.add(p3);
        
        try {
            SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
            Date tanggalPeriksa = formatter.parse("10/10/2025");
            RekamMedik06 rm1 = new RekamMedik06(1, p1);
            rm1.tambahPemeriksaan(new Pemeriksaan06(1, tanggalPeriksa, "Demam", "Infeksi Virus", "Istirahat Total", "Paracetamol", d1));
            rm1.tambahPemeriksaan(new Pemeriksaan06(2, tanggalPeriksa, "Batuk ringan", "Pemulihan", "Cek Rutin", "Tidak Ada", d1));
            p1.setRekamMedik(rm1);
            
            RekamMedik06 rm2 = new RekamMedik06(2, p2);
            rm2.tambahPemeriksaan(new Pemeriksaan06(1, tanggalPeriksa, "Sakit Gigi", "Karies", "Cabut Gigi", "Anti Nyeri", d2));
            rm2.tambahPemeriksaan(new Pemeriksaan06(2, tanggalPeriksa, "Kontrol", "Sehat", "Perawatan Pasca Cabut", "Tidak Ada", d2));
            p2.setRekamMedik(rm2);
            
        } catch (ParseException e) {
            System.err.println("Gagal Menginisialisasi Tanggal Awal.");
        }
    }

    static void tambahPasien() {
        System.out.println("\n--- Tambah Pasien ---");
        int id = daftarPasien.size() + 101; 
        
        System.out.print("Masukkan Nama Pasien: ");
        String nama = sc.nextLine();
        
        boolean jk;
        while (true) {
            System.out.print("Masukkan Jenis Kelamin (L/P): ");
            String inputJK = sc.nextLine().toUpperCase();
            if (inputJK.equals("L")) {
                jk = true;
                break;
            } else if (inputJK.equals("P")) {
                jk = false;
                break;
            } else {
                System.out.println("Input Tidak Valid. Masukkan 'L' Atau 'P'.");
            }
        }
        
        System.out.print("Masukkan Alamat: ");
        String alamat = sc.nextLine();
        
        System.out.print("Masukkan No. Telp: ");
        String noTelp = sc.nextLine();

        Pasien06 pasienBaru = new Pasien06(id, nama, jk, alamat, noTelp);
        daftarPasien.add(pasienBaru);
        
        RekamMedik06 rmBaru = new RekamMedik06(daftarPasien.size(), pasienBaru);
        pasienBaru.setRekamMedik(rmBaru);

        System.out.println("Pasien " + nama + " (ID: " + id + ") berhasil ditambahkan.");
    }
    
    static void tampilkanDaftarPasien() {
        System.out.println("\n--- Daftar Pasien ---");
        if (daftarPasien.isEmpty()) {
            System.out.println("Belum ada data Pasien.");
            return;
        }

        for (Pasien06 pasien : daftarPasien) {
            pasien.displayInfo(); 
            System.out.println("-------------------------");
        }
    }

    static void tambahDokter() {
        System.out.println("\n--- Tambah Dokter ---");
        int id = daftarDokter.size() + 1; 
        
        System.out.print("Masukkan Nama Dokter: ");
        String nama = sc.nextLine();
        
        boolean jk;
        while (true) {
            System.out.print("Masukkan Jenis Kelamin (L/P): ");
            String inputJK = sc.nextLine().toUpperCase();
            if (inputJK.equals("L")) {
                jk = true;
                break;
            } else if (inputJK.equals("P")) {
                jk = false;
                break;
            } else {
                System.out.println("Input tidak valid. Masukkan 'L' atau 'P'.");
            }
        }
        
        System.out.print("Masukkan Alamat: ");
        String alamat = sc.nextLine();
        
        System.out.print("Masukkan No. Telp: ");
        String noTelp = sc.nextLine();
        
        System.out.print("Masukkan Spesialisasi: ");
        String spesialisasi = sc.nextLine();

        Dokter06 dokterBaru = new Dokter06(id, nama, jk, alamat, noTelp, spesialisasi);
        daftarDokter.add(dokterBaru);

        System.out.println("Dokter " + nama + " (ID: " + id + ") berhasil ditambahkan.");
    }
    
    static void tampilkanDaftarDokter() {
        System.out.println("\n--- Daftar Dokter ---");
        if (daftarDokter.isEmpty()) {
            System.out.println("Belum ada data Dokter.");
            return;
        }

        for (Dokter06 dokter : daftarDokter) {
            dokter.displayInfo(); 
            System.out.println("-------------------------");
        }
    }
    
    static void tambahRiwayatPemeriksaan() {
        System.out.println("\n--- Tambah Riwayat Pemeriksaan ---");
        
        if (daftarPasien.isEmpty() || daftarDokter.isEmpty()) {
            System.out.println("Pastikan sudah ada data Pasien dan Dokter.");
            return;
        }
        
        tampilkanDaftarPasien();
        System.out.print("Masukkan ID Pasien yang akan ditambah riwayat: ");
        int idPasien;
        try {
            idPasien = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("ID Pasien harus berupa angka.");
            return;
        }
        
        Pasien06 pasienTerpilih = null;
        for (Pasien06 p : daftarPasien) {
            if (p.getId() == idPasien) {
                pasienTerpilih = p;
                break;
            }
        }
        
        if (pasienTerpilih == null) {
            System.out.println("Pasien dengan ID " + idPasien + " tidak ditemukan.");
            return;
        }

        RekamMedik06 rm = pasienTerpilih.getRekamMedik();
        int idPeriksa = rm.getDaftarPemeriksaan().size() + 1;
        Date tanggal = null;
        while (tanggal == null) {
             System.out.print("Masukkan Tanggal Pemeriksaan (dd/MM/yyyy): "); 
             String inputTanggal = sc.nextLine();
             try {
                 tanggal = formatterDate.parse(inputTanggal); 
             } catch (ParseException e) {
                 System.out.println("Format tanggal salah. Gunakan dd/MM/yyyy.");
             }
        }
        
        System.out.print("Masukkan Keluhan: ");
        String keluhan = sc.nextLine();
        System.out.print("Masukkan Diagnosa: ");
        String diagnosa = sc.nextLine();
        System.out.print("Masukkan Tindakan: ");
        String tindakan = sc.nextLine();
        System.out.print("Masukkan Obat: ");
        String obat = sc.nextLine();
        
        tampilkanDaftarDokter();
        System.out.print("Masukkan ID Dokter yang memeriksa: ");
        int idDokter;
        try {
            idDokter = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("ID Dokter harus berupa angka.");
            return;
        }
        
        Dokter06 dokterTerpilih = null;
        for (Dokter06 d : daftarDokter) {
            if (d.getId() == idDokter) {
                dokterTerpilih = d;
                break;
            }
        }
        
        if (dokterTerpilih == null) {
            System.out.println("Dokter dengan ID " + idDokter + " tidak ditemukan.");
            return;
        }

        Pemeriksaan06 pbaru = new Pemeriksaan06(idPeriksa, tanggal, keluhan, diagnosa, tindakan, obat, dokterTerpilih);
        rm.tambahPemeriksaan(pbaru);

        System.out.println("Riwayat Pemeriksaan ke-" + idPeriksa + " untuk Pasien " + pasienTerpilih.getNama() + " berhasil ditambahkan.");
    }
    
    static void tampilkanRiwayatPemeriksaan() {
        System.out.println("\n--- Riwayat Pemeriksaan Pasien ---");
        
        tampilkanDaftarPasien();
        System.out.print("Masukkan ID Pasien yang akan dilihat riwayatnya: ");
        int idPasien;
        try {
            idPasien = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("ID Pasien harus berupa angka.");
            return;
        }
        
        Pasien06 pasienTerpilih = null;
        for (Pasien06 p : daftarPasien) {
            if (p.getId() == idPasien) {
                pasienTerpilih = p;
                break;
            }
        }
        
        if (pasienTerpilih == null) {
            System.out.println("Pasien dengan ID " + idPasien + " tidak ditemukan.");
            return;
        }
        
        RekamMedik06 rm = pasienTerpilih.getRekamMedik();
        System.out.println("\n--- Riwayat Rekam Medik Pasien: " + pasienTerpilih.getNama() + " (ID RM: " + rm.getId() + ") ---");
        
        List<Pemeriksaan06> riwayat = rm.getDaftarPemeriksaan();
        if (riwayat.isEmpty()) {
            System.out.println("Pasien ini belum memiliki riwayat pemeriksaan.");
            return;
        }
        
        for (Pemeriksaan06 periksa : riwayat) {
            System.out.println("Pemeriksaan ID: " + periksa.getId());
            System.out.println("Tanggal: " + formatterDate.format(periksa.getTanggalPemeriksaan()));
            System.out.println("Dokter: " + periksa.getDokter().getNama() + " (" + periksa.getDokter().getSpesialis() + ")");
            System.out.println("Keluhan: " + periksa.getKeluhan());
            System.out.println("Diagnosa: " + periksa.getDiagnosa());
            System.out.println("Tindakan: " + periksa.getTindakan());
            System.out.println("Obat: " + periksa.getObat());
            System.out.println("-------------------------");
        }
    }
    
    static void updateDataPasien() {
        System.out.println("\n--- Update Data Pasien ---");
        
        if (daftarPasien.isEmpty()) {
            System.out.println("Belum ada data Pasien untuk diupdate.");
            return;
        }
        
        tampilkanDaftarPasien(); 
        
        System.out.print("Masukkan ID Pasien yang akan diupdate: ");
        int idPasienUpdate;
        try {
            idPasienUpdate = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Input ID harus berupa angka.");
            return;
        }
        
        Pasien06 pasienToUpdate = null;
        for (Pasien06 p : daftarPasien) {
            if (p.getId() == idPasienUpdate) {
                pasienToUpdate = p;
                break;
            }
        }
        
        if (pasienToUpdate == null) {
            System.out.println("Pasien dengan ID " + idPasienUpdate + " tidak ditemukan.");
            return;
        }

        System.out.println("\nData Pasien saat ini:");
        pasienToUpdate.displayInfo();
        
        System.out.println("\nMasukkan data baru (kosongkan jika tidak ingin diubah):");
        
        System.out.print("Nama Baru (" + pasienToUpdate.getNama() + "): ");
        String namaBaru = sc.nextLine();
        if (!namaBaru.trim().isEmpty()) {
            pasienToUpdate.setNama(namaBaru);
        }
        
        System.out.print("Alamat Baru (" + pasienToUpdate.getAlamat() + "): ");
        String alamatBaru = sc.nextLine();
        if (!alamatBaru.trim().isEmpty()) {
            pasienToUpdate.setAlamat(alamatBaru);
        }

        System.out.print("No. Telp Baru (" + pasienToUpdate.getNoTelp() + "): ");
        String noTelpBaru = sc.nextLine();
        if (!noTelpBaru.trim().isEmpty()) {
            pasienToUpdate.setNoTelp(noTelpBaru);
        }
        
        while (true) {
            System.out.print("Jenis Kelamin Baru (L/P, saat ini " + pasienToUpdate.getJenisKelaminString() + "): ");
            String inputJK = sc.nextLine().toUpperCase();
            if (inputJK.isEmpty()) {
                break; 
            } else if (inputJK.equals("L")) {
                pasienToUpdate.setJenisKelamin(true);
                break;
            } else if (inputJK.equals("P")) {
                pasienToUpdate.setJenisKelamin(false);
                break;
            } else {
                System.out.println("Input tidak valid. Masukkan 'L' atau 'P'.");
            }
        }
    }

    private static void updateDataDokter() {
        System.out.println("\n--- Update Data Dokter ---");
        
        if (daftarDokter.isEmpty()) {
            System.out.println("Belum ada data Dokter untuk diupdate.");
            return;
        }
        
        tampilkanDaftarDokter();
        
        System.out.print("Masukkan ID Dokter yang akan diupdate: ");
        int idDokterUpdate;
        try {
            idDokterUpdate = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Input ID harus berupa angka.");
            return;
        }
        
        Dokter06 dokterToUpdate = null;
        for (Dokter06 d : daftarDokter) {
            if (d.getId() == idDokterUpdate) {
                dokterToUpdate = d;
                break;
            }
        }
        
        if (dokterToUpdate == null) {
            System.out.println("Dokter dengan ID " + idDokterUpdate + " tidak ditemukan.");
            return;
        }

        System.out.println("\nData Dokter saat ini:");
        dokterToUpdate.displayInfo();
        
        System.out.println("\nMasukkan data baru (kosongkan jika tidak ingin diubah):");
        
        System.out.print("Nama Baru (" + dokterToUpdate.getNama() + "): ");
        String namaBaru = sc.nextLine();
        if (!namaBaru.trim().isEmpty()) {
            dokterToUpdate.setNama(namaBaru);
        }
        
        System.out.print("Alamat Baru (" + dokterToUpdate.getAlamat() + "): ");
        String alamatBaru = sc.nextLine();
        if (!alamatBaru.trim().isEmpty()) {
            dokterToUpdate.setAlamat(alamatBaru);
        }

        System.out.print("No. Telp Baru (" + dokterToUpdate.getNoTelp() + "): ");
        String noTelpBaru = sc.nextLine();
        if (!noTelpBaru.trim().isEmpty()) {
            dokterToUpdate.setNoTelp(noTelpBaru);
        }

        System.out.print("Spesialisasi Baru (" + dokterToUpdate.getSpesialis() + "): ");
        String spesialisasiBaru = sc.nextLine();
        if (!spesialisasiBaru.trim().isEmpty()) {
            dokterToUpdate.setSpesialis(spesialisasiBaru);
        }
        
        while (true) {
            System.out.print("Jenis Kelamin Baru (L/P, saat ini " + dokterToUpdate.getJenisKelaminString() + "): ");
            String inputJK = sc.nextLine().toUpperCase();
            if (inputJK.isEmpty()) {
                break; 
            } else if (inputJK.equals("L")) {
                dokterToUpdate.setJenisKelamin(true);
                break;
            } else if (inputJK.equals("P")) {
                dokterToUpdate.setJenisKelamin(false);
                break;
            } else {
                System.out.println("Input tidak valid. Masukkan 'L' atau 'P'.");
            }
        }

        System.out.println("\n✅ Data Dokter ID " + idDokterUpdate + " berhasil diupdate.");
        dokterToUpdate.displayInfo();
    }
    
    public static void main(String[] args) {
        inisialisasiDataAwal();
        do {
            tampilkanMenu();
            try {
                switch (pilihan) {
                    case 1:
                        tambahPasien();
                        break;
                    case 2:
                        updateDataPasien();
                        break;
                    case 3:
                        tampilkanDaftarPasien();
                        break;
                    case 4:
                        tambahDokter();
                        break;
                    case 5:
                        updateDataDokter();
                        break;
                    case 6:
                        tampilkanDaftarDokter();
                        break;
                    case 7:
                        tambahRiwayatPemeriksaan();
                        break;
                    case 8:
                        tampilkanRiwayatPemeriksaan();
                        break;
                    case 9:
                        System.out.println("Program Selesai. Sampai jumpa!");
                        break;
                    default:
                        System.out.println("Pilihan tidak valid. Silakan coba lagi.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka. Silakan coba lagi.");
            } catch (Exception e) {
                System.out.println("Terjadi kesalahan: " + e.getMessage());
                pilihan = 0;
            }
        } while (pilihan != 9);
    }   
}