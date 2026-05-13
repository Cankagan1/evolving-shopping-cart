class Sepet {

    double toplam = 1000;

    public double indirimHesapla(String tip) {

        if(tip.equals("ogrenci")) {
            return toplam * 0.10;
        }

        else if(tip.equals("vip")) {
            return toplam * 0.30;
        }

        else if(tip.equals("bayram")) {
            return toplam * 0.20;
        }

        return 0;
    }
}

public class main {

    public static void main(String[] args) {

        Sepet sepet = new Sepet();

        double sonuc = sepet.indirimHesapla("vip");

        System.out.println("İndirim miktarı: " + sonuc);
    }
}