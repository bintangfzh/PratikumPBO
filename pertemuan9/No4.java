package pertemuan9;

class Hewann {
    protected String nama;

    public void makan() {
        System.out.println(nama + " sedang makan.");
    }
}

class Kucing extends Hewann {
    public Kucing(String nama) {
        this.nama = nama;
    }

    public String display() {
        return nama;
    }
}

public class No4 {
    public static void main(String[] args) {
        Kucing kucing = new Kucing("Lucaa");
        System.out.println("Nama Hewan: " + kucing.display());
        kucing.makan();
    }
}
