public class IndirimFactory {

    public static Indirim olustur(String tip) {

        if (tip.equals("ogrenci"))
            return new OgrenciIndirimi();

        if (tip.equals("vip"))
            return new VipIndirimi();

        return new BayramIndirimi();
    }
}