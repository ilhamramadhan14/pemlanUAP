public class Mobil extends Kendaraan{
    private int jumlahKursi;

    public Mobil(String kode, String nama, double harga, int jumlahKursi){
        super(kode, nama, harga);
        this.jumlahKursi = jumlahKursi;
    }

    public int getJumlahKursi(){
        return jumlahKursi;
    }

    public void setJumlahKursi(int jumlahKursi){
        this.jumlahKursi = jumlahKursi;
    }

    @Override
    public double hitungBiayaDasar(int lamaSewa){
        double totalBiaya = lamaSewa * getHargaSewaPerHari();
        if(jumlahKursi > 5){
            totalBiaya += 50000;
        }
        return totalBiaya;
    }

    @Override
    public void tampilInfo(){
        System.out.print("[MOBIL] ");
        super.tampilInfo();
        String status;
        if(isTersedia()){
            status = "Tersedia";
        } else{
            status = "Disewa";
        }
        System.out.printf("| Kursi: %-2d | Tarif: Rp%,.0f/hari | Status: %s\n", getJumlahKursi(), getHargaSewaPerHari(), status);
    }
}