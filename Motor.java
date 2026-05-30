public class Motor extends Kendaraan{
    private String jenisTransmisi;

    public Motor(String kode, String nama, double harga, String jenisTransmisi){
        super(kode, nama, harga);
        this.jenisTransmisi = jenisTransmisi;
    }

    public String getJenisTransmisi(){
        return jenisTransmisi;
    }

    public void setJenisTransmisi(String jenis){
        this.jenisTransmisi = jenis;
    }

    @Override
    public double hitungBiayaDasar(int lamaSewa){
        double totalBiaya = lamaSewa * getHargaSewaPerHari();
        if(jenisTransmisi.equalsIgnoreCase("Matik")){
            totalBiaya += (10000 * lamaSewa);
        }
        return totalBiaya;
    }

    @Override
    public void tampilInfo(){
        System.out.print("[MOTOR] ");
        super.tampilInfo();
        String status;
        if(isTersedia()){
            status = "Tersedia";
        } else{
            status = "Disewa";
        }
        System.out.printf("| Transmisi: %-5s | Tarif: Rp%,.0fhari | Status: %s\n", getJenisTransmisi(), getHargaSewaPerHari(), status);
    }
}