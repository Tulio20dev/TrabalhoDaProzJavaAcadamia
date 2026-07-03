package org.gabriel.repositorio;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoRepositorio {
        public static Connection connection () throws SQLException {
            return DriverManager.getConnection("jdbc:mysql://sql5.freesqldatabase.com:3306/sql5832132","sql5832132","Ria7VXJwBP");
        }
}
