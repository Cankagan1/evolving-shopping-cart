public class main {

    public static void main(String[] args) {

        double toplam = 1000;

        Indirim indirim = IndirimFactory.olustur("vip");

        double sonuc = indirim.hesapla(toplam);

        System.out.println("Sonuc: " + sonuc);
    }
}