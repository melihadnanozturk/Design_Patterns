package config;

public final class DatabaseConnection {

    private static volatile DatabaseConnection instance;
    public String dbUser;

    public DatabaseConnection(String dbUser) {
        this.dbUser = dbUser;
    }

    public static DatabaseConnection getInstance(String dbUser) {

        DatabaseConnection dbConn = instance;

        if (dbConn != null) return dbConn;

        synchronized (DatabaseConnection.class) {
            if (instance == null) {
                instance = new DatabaseConnection(dbUser);
            }
            return instance;
        }
    }
}
