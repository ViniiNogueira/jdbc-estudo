package application;

import db.DB;
import db.DbException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class Program {
    public static void main(String[] args) {

//  transacao é uma operacao que precisa manter a consistencia do banco de dados
//  preicsa ter 4 propriedades (atomica, consistente, isolada e duravel)

        Connection connection = null;
        Statement st = null;

        try {
            connection = DB.getConnection();
            connection.setAutoCommit(false); // nao é para aceitar operacoes automaticamente

            st = connection.createStatement();

            int linhas1 = st.executeUpdate(
                    "UPDATE  seller " +
                    "SET BaseSalary = 2900 " +
                    "WHERE departmentId = 1 ");


//            int x = 1;
//            if (x < 2) {
//                throw new SQLException("Erro Falso");
//                }

            int linhas2 = st.executeUpdate(
                    "UPDATE  seller " +
                            "SET BaseSalary = 3090 " +
                            "WHERE departmentId = 2 ");

            connection.commit();

            System.out.println("linhas1: " + linhas1);
            System.out.println("linhas2: " + linhas2);


        } catch (SQLException e) {
            try {
                connection.rollback();
                throw new DbException("transacao voltou e nao foi concluida, causada por: " + e.getMessage());
            } catch (SQLException ex) {
//                Catch de erro no rollback
                throw new DbException("erro no rollback: " + ex.getMessage());
            }
        } finally {
            DB.closeStatement(st);
            DB.closeConnection();
        }

        }
    }