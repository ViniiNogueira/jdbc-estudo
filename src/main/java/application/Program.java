package application;

import db.DB;

import java.sql.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class Program {
    public static void main(String[] args) {

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        Connection connection = null;
        PreparedStatement ps = null;

        try {
            connection = DB.getConnection();


//             EXEMPLO: adicao de novo vendedor
//            ps = connection.prepareStatement(
//                    "INSERT INTO seller "
//                    + " (Name , Email , BirthDate , BaseSalary , DepartmentID) "
//                    + "VALUES "
//                    + " (? , ? , ? , ?, ? ) ",
//                    Statement.RETURN_GENERATED_KEYS);  // place holder -> lugar aonde vc preenche dps os valores (como sao 5 valores, serao 5 interrogacoes)
//
//                ps.setString(1 , "Vinicius Jr");
//                ps.setString(2 , "vinicius@gmail.com");
//                ps.setDate(3 , new java.sql.Date(sdf.parse("22/04/1985").getTime() ));
//                ps.setDouble(4, 2500.00);
//                ps.setInt(5 , 4);

                ps = connection.prepareStatement(
                        "INSERT INTO department (Name) VALUE ('D1') , ('D2')",
                        Statement.RETURN_GENERATED_KEYS);

                //o execute update mostra quantas linhas foram alteradas
                int linhasAfetadas = ps.executeUpdate();

                if (linhasAfetadas > 0) {
                    ResultSet rs = ps.getGeneratedKeys();
                    while (rs.next()) {
                        int id = rs.getInt(1);
                        System.out.println("ID: " + id);
                    }

                } else {
                    System.out.println("nenhuma linhas afetadas");
                }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DB.closeStatement(ps);
            DB.closeConnection();
            }
        }
    }