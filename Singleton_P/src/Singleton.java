import config.DatabaseConnection;

import javax.xml.crypto.Data;

class Singleton {

    void main(String[] args) {
        System.out.println("If you see the same value, then singleton was reused (yay!)" + "\n" +
                "If you see different values, then 2 singletons were created (booo!!)" + "\n\n" +
                "RESULT:" + "\n");
        Thread threadFoo = new Thread(new ThreadFoo());
        Thread threadBar = new Thread(new ThreadBar());
        threadFoo.start();
        threadBar.start();

    }

    static class ThreadFoo implements Runnable {
        @Override
        public void run() {
            DatabaseConnection singleton = DatabaseConnection.getInstance("Leyla");
            System.out.println(singleton.dbUser);
        }
    }

    static class ThreadBar implements Runnable {
        @Override
        public void run() {
            DatabaseConnection singleton = DatabaseConnection.getInstance("Mecnun");
            System.out.println(singleton.dbUser);
        }
    }
}