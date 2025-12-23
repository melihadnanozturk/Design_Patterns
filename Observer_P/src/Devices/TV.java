package Devices;

public class TV implements Observer {

    @Override
    public void update(String message) {
        System.out.println("TV Device //  Discount news :  !!! " + message + "!!!");

    }
}
