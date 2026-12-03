package pertemuan9;

class Hewan {
    protected String macam;
    protected String contoh;

    public Hewan(String macam, String contoh) {
        this.macam = macam;
        this.contoh = contoh;
    }

    public String getMacam() {
        return macam;
    }

    public String getContoh() {
        return contoh;
    }
}

class JenisHewan extends Hewan {
    public JenisHewan(String macam, String contoh) {
        super(macam, contoh);
    }
}

public class No1 {
    public static void main(String[] args) {
        JenisHewan[] daftarHewan = {
            new JenisHewan("hewan berkaki dua", "kangguru, ayam, bebek, dll"),
            new JenisHewan("hewan berkaki enam", "capung, nyamuk, kupu-kupu, dll"),
            new JenisHewan("hewan berkaki empat", "kucing, anjing, kuda, dll"),
            new JenisHewan("hewan berkaki delapan", "kepiting, belalang, laba-laba, dll")
        };

        System.out.println("Macam-macam hewan:");
        for (JenisHewan h : daftarHewan) {
            System.out.println("- " + h.getMacam());
        }

        System.out.println("Contoh hewan:");
        for (JenisHewan h : daftarHewan) {
            System.out.println("- " + h.getMacam() + ": " + h.getContoh());
        }
    }
}
