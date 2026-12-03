package pertemuan9;

class Produk {
    protected String judul;
    protected String penulis;

    public Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    public String getInfoProduk() {
        return judul + " | " + penulis;
    }
}

class Komik extends Produk {
    public Komik(String judul, String penulis) {
        super(judul, penulis);
    }

    @Override
    public String getInfoProduk() {
        return "Komik -> Judul: " + judul + ", Penulis: " + penulis;
    }
}

class Games extends Produk {
    public Games(String judul, String penulis) {
        super(judul, penulis);
    }

    @Override
    public String getInfoProduk() {
        return "Game -> Judul: " + judul + ", Penulis: " + penulis;
    }
}

public class No5 {
    public static void main(String[] args) {
        Komik komik = new Komik("ABC", "capcipcup");
        Games game = new Games("Staree", "Abin");

        System.out.println(komik.getInfoProduk());
        System.out.println(game.getInfoProduk());
    }
}
