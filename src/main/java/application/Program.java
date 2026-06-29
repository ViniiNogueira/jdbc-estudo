package application;

import db.DB;
import db.DBintegrityException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class Program {
    public static void main(String[] args) {

        Connection connection = null;
        PreparedStatement ps = null;

        try {
            connection = DB.getConnection();
            ps = connection.prepareStatement(
                    "DELETE FROM department "
                    + " WHERE "
                    + " Id = ?");

            ps.setInt(1 , 2);


            int linhasAfetadas = ps.executeUpdate();

            System.out.println("Linhas afetadas: " + linhasAfetadas);

        } catch (SQLException e) {
            throw new DBintegrityException(e.getMessage());
        } finally {
            DB.closeStatement(ps);
            DB.closeConnection();
        }

        }
    }