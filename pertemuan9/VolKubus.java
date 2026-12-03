package pertemuan9;

class Kubus {
    private double sisi;

    public Kubus(double sisi) {
        this.sisi = sisi;
    }

    public double getSisi() {
        return sisi;
    }

    public void setSisi(double sisi) {
        this.sisi = sisi;
    }

    public double hitungVolume() {
        return sisi * sisi * sisi;
    }
}

public class VolKubus {
    public static void main(String[] args) {
        Kubus k = new Kubus(5.0);
        System.out.println("Sisi Kubus: " + k.getSisi());
        System.out.println("Volume Kubus: " + k.hitungVolume());
    }
}
