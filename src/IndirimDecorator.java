public abstract class IndirimDecorator implements Indirim {

    protected Indirim wrappee;

    public IndirimDecorator(Indirim wrappee) {
        this.wrappee = wrappee;
    }
}