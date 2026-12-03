package pertemuan9;

class ProdukNo6 {
    protected String judul;
    protected String penulis;

    public ProdukNo6(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    public String getInfoProduk() {
        return judul + " | " + penulis;
    }
}

class KomikNo6 extends ProdukNo6 {
    private int jumlahHalaman;

    public KomikNo6(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public String getInfoProduk() {
        return "Komik -> Judul: " + judul + ", Penulis: " + penulis + ", Jumlah Halaman: " + jumlahHalaman;
    }
}

class GamesNo6 extends ProdukNo6 {
    private int waktuMain;

    public GamesNo6(int waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    public String getInfoProduk() {
        return "Game -> Judul: " + judul + ", Penulis: " + penulis + ", Waktu Main: " + waktuMain + " jam";
    }
}

public class No6 {
    public static void main(String[] args) {
        KomikNo6 komik = new KomikNo6(134, "ABC", "capcipcup");
        GamesNo6 game = new GamesNo6(5, "Staree", "Abin");

        System.out.println(komik.getInfoProduk());
        System.out.println(game.getInfoProduk());
    }
}
