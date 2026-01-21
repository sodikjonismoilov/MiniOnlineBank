package banking;

import java.sql.Connection;

import static banking.DatabaseConnection.getConnection;

public class Bank {
    public static void main(String[] args) {
        Connection conn = getConnection();
        if (conn != null) {
            System.out.println("Connection successful!");
            try {
                conn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            System.out.println("Connection failed!");
        }
    }

}
