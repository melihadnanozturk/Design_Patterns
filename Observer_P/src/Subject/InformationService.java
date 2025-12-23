package Subject;

import Devices.Observer;

import java.util.ArrayList;
import java.util.List;

public class InformationService implements Subject {

    private List<Observer> observers = new ArrayList<>();
    private String informationMessage;

    @Override
    public void registerObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        observers.forEach(observer -> {
            observer.update(this.informationMessage);
        });
    }

    public void setInformationMessage(String informationMessage) {
        this.informationMessage = informationMessage;
    }
}
