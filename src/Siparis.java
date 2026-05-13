import java.util.*;

public class Siparis {

    List<Observer> observers = new ArrayList<>();

    public void ekle(Observer o) {
        observers.add(o);
    }

    public void bildirimGonder(String mesaj) {
        for (Observer o : observers) {
            o.guncelle(mesaj);
        }
    }
}