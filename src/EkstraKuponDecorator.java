public class EkstraKuponDecorator extends IndirimDecorator {

    public EkstraKuponDecorator(Indirim wrappee) {
        super(wrappee);
    }

    public double hesapla(double tutar) {
        return wrappee.hesapla(tutar) + 50;
    }
}