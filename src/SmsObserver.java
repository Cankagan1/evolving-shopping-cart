public class SmsObserver implements Observer {
    public void guncelle(String mesaj) {
        System.out.println("SMS: " + mesaj);
    }
}