package Devices;

public class Phone implements Observer {
    @Override
    public void update(String message) {
        System.out.println("Phone Device //  Discount news :  !!! " + message + "!!!");
    }
}
