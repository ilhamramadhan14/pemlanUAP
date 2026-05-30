import java.util.Scanner;

public class TesGoDrive {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        GoDriveRentalSystem rentalSystem = new GoDriveRentalSystem();

        rentalSystem.tambahKendaraan(new Mobil("MBL01", "Toyota Avanza", 350000, 7));
        rentalSystem.tambahKendaraan(new Mobil("MBL02", "Daihatsu Sigra", 300000, 7));
        rentalSystem.tambahKendaraan(new Mobil("MBL03", "Honda Brio", 280000, 5));
        rentalSystem.tambahKendaraan(new Motor("MTR01", "Honda Vario", 80000, "Matik"));
        rentalSystem.tambahKendaraan(new Motor("MTR02", "Yamaha NMAX", 100000, "Matik"));
        rentalSystem.tambahKendaraan(new Motor("MTR03", "Kawasaki KLX", 90000, "Manual"));

        int menu = 0;
        while(menu != 5){
            System.out.println("\n====== MENU GO DRIVE RENTAL SYSTEM ======");
            System.out.println("1. Tambah Kendaraan");
            System.out.println("2. Tampilkan Daftar Armada");
            System.out.println("3. Sewa Kendaraan");
            System.out.println("4. Kembalikan Kendaraan");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            menu = input.nextInt();
            input.nextLine(); 

            switch(menu){
                case 1:
                    System.out.print("Masukkan jenis kendaraan (mobil/motor): ");
                    String jenis = input.nextLine();
                    System.out.print("Masukkan kode kendaraan: ");
                    String kode = input.nextLine();
                    System.out.print("Masukkan nama kendaraan: ");
                    String nama = input.nextLine();
                    System.out.print("Masukkan harga sewa per hari: ");
                    double harga = input.nextDouble();
                    
                    if(jenis.equalsIgnoreCase("mobil")){
                        System.out.print("Masukkan kapasitas kursi: ");
                        int kursi = input.nextInt();
                        rentalSystem.tambahKendaraan(new Mobil(kode, nama, harga, kursi));
                        System.out.println("[INFO] Kendaraan berhasil ditambahkan: " + nama + " (" + kode + ")");
                    }else if(jenis.equalsIgnoreCase("motor")){
                        input.nextLine();
                        System.out.print("Masukkan jenis transmisi (Matik/Manual): ");
                        String transmisi = input.nextLine();
                        rentalSystem.tambahKendaraan(new Motor(kode, nama, harga, transmisi));
                        System.out.println("[INFO] Kendaraan berhasil ditambahkan: " + nama + " (" + kode + ")");
                    }else{
                        System.out.println("[ERROR] Jenis kendaraan tidak valid!");
                    }
                    break;

                case 2:
                    rentalSystem.tampilkanDaftarKendaraan();
                    break;

                case 3:
                    System.out.print("Masukkan kode kendaraan yang ingin disewa: ");
                    String kodeSewa = input.nextLine();
                    System.out.print("Masukkan durasi sewa (dalam hari): ");
                    int lamaSewa = input.nextInt();
                    input.nextLine(); 
                    System.out.print("Apakah Anda Member VIP? (y/n): ");
                    String inputVip = input.nextLine();
                    boolean isVip = inputVip.equalsIgnoreCase("y");

                    try{
                        Kendaraan kendaraanSewa = null;
                        for (Kendaraan k : rentalSystem.getDaftarKendaraan()) {
                            if (k.getKodeKendaraan().equalsIgnoreCase(kodeSewa)) {
                                kendaraanSewa = k;
                                break;
                            }
                        }
                        rentalSystem.sewaKendaraan(kodeSewa, lamaSewa);
                        
                        System.out.println("\n=== TRANSAKSI SEWA GODRIVE ===");
                        System.out.println("Kendaraan Berhasil Disewa!");
                        System.out.println("Unit          : " + kendaraanSewa.getNamaKendaraan() + " (" + kendaraanSewa.getKodeKendaraan() + ")");
                        System.out.println("Lama Sewa     : " + lamaSewa + " hari");
                        
                        double biayaDasar = lamaSewa * kendaraanSewa.getHargaSewaPerHari();
                        System.out.printf("Biaya Dasar Harian : Rp %,.0f\n", biayaDasar);
                        
                        double totalBiaya = kendaraanSewa.hitungBiayaDasar(lamaSewa);
                        double tambahan = totalBiaya - biayaDasar;
                        
                        if(kendaraanSewa instanceof Mobil mobilSewa && mobilSewa.getJumlahKursi() > 5){
                            System.out.printf("Tambahan Kursi (>5): Rp %,d\n", (long)tambahan);
                        }else if(kendaraanSewa instanceof Motor motorSewa && motorSewa.getJenisTransmisi().equalsIgnoreCase("Matik")){
                            System.out.printf("Tambahan Asuransi Matik: Rp %,d\n", (long)tambahan);
                        }

                        double diskon = 0;
                        if(isVip){
                            diskon += (totalBiaya * 0.10); 
                            System.out.printf("Diskon Member VIP (10%%): -Rp %,.0f\n", (totalBiaya * 0.10));
                        }
                        
                        if(lamaSewa > 7){
                             double diskon7Hari = totalBiaya * 0.05; 
                             diskon += diskon7Hari;
                             System.out.printf("Diskon > 7 hari (5%%): -Rp %,.0f\n", diskon7Hari);
                        }

                        double biayaAkhir = totalBiaya - diskon;
                        System.out.println("---------------------------------");
                        System.out.printf("TOTAL BIAYA AKHIR: Rp %,.0f\n", biayaAkhir);

                    } catch (KendaraanTidakTersediaException e){
                        e.printStackTrace(); 
                    }
                    break;

                case 4:
                    System.out.print("Masukkan kode kendaraan yang ingin dikembalikan: ");
                    String kodeKembali = input.nextLine();
                    rentalSystem.kembalikanKendaraan(kodeKembali);
                    break;

                case 5:
                    System.out.println("Keluar dari program. Terima kasih!");
                    break;

                default:
                    System.out.println("Menu tidak valid!");
            }
        }
    }
}
