package application;

import db.DB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class Program {
    public static void main(String[] args) {
        // atualizar o salario de um vendedor

        Connection connection = null;
        PreparedStatement ps = null;

        try {
            connection = DB.getConnection();

            ps = connection.prepareStatement(
                    "UPDATE seller "
                    + " SET BaseSalary = BaseSalary + ? "
                    + " WHERE "
                    + " (DepartmentID = ? )");

            ps.setDouble(1 , 500);
            ps.setInt(2, 2);

            int linhasAfetadas = ps.executeUpdate();

            System.out.println("Linhas afetadas: " + linhasAfetadas);

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DB.closeStatement(ps);
            DB.closeConnection();
        }

        }
    }