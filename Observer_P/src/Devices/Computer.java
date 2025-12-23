package Devices;

public class Computer implements Observer {
    @Override
    public void update(String message) {
        System.out.println("Computer Device //  Discount news :  !!! " + message + "!!!");

    }
}
