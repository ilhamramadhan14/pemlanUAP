import java.util.ArrayList;

public class GoDriveRentalSystem {
    private ArrayList<Kendaraan> daftarKendaraan;

    public GoDriveRentalSystem(){
        daftarKendaraan = new ArrayList<>();
    }

    public void tambahKendaraan(Kendaraan k){
        daftarKendaraan.add(k);
    }

    public ArrayList<Kendaraan> getDaftarKendaraan(){
        return daftarKendaraan;
    }

    public void tampilkanDaftarKendaraan(){
        System.out.println("\n=== DAFTAR ARMADA GODRIVE ===");
        for(int i = 0; i < daftarKendaraan.size(); i++){
            System.out.print((i + 1) + ". ");
            daftarKendaraan.get(i).tampilInfo();
        }
    }

    public void sewaKendaraan(String kode, int lamaSewa) throws KendaraanTidakTersediaException{
        boolean ketemu = false;
        for(Kendaraan k : daftarKendaraan){
            if(k.getKodeKendaraan().equalsIgnoreCase(kode)){
                ketemu = true;
                if(!k.isTersedia()){
                    throw new KendaraanTidakTersediaException("Kendaraan dengan kode " + kode + " gagal disewa. Alasan: Kendaraan sedang disewa!");
                }
                k.setTersedia(false);
                break;
            }
        }
        if(!ketemu){
            throw new KendaraanTidakTersediaException("Kendaraan dengan kode " + kode + " gagal disewa. Alasan: Kendaraan tidak ditemukan!");
        }
    }

    public void kembalikanKendaraan(String kode){
        boolean ketemu = false;
        for(Kendaraan k : daftarKendaraan){
            if(k.getKodeKendaraan().equalsIgnoreCase(kode)){
                ketemu = true;
                if(!k.isTersedia()){
                    k.setTersedia(true);
                    System.out.println("[INFO] Kendaraan " + k.getNamaKendaraan() + " (" + k.getKodeKendaraan() + ") berhasil dikembalikan. Status: Tersedia.");
                } else{
                    System.out.println("[INFO] Kendaraan tersebut tidak sedang disewa.");
                } 
                break;
            } 
        }
        if(!ketemu){
            System.out.println("[ERROR] Kendaraan tidak ditemukan!");
        }
    
    }



}