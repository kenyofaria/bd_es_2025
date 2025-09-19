package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

/**
 * Hello world!
 *
 */
public class App 
{

    private static void insere(Connection conn) throws SQLException{
        PreparedStatement ps = conn.prepareStatement("insert into projetos (nome) values (?)");
        ps.setString(1, "projeto chegar");
        ps.execute();
        ps.close();
    }

    private static void atualiza(Connection conn) throws SQLException {
        PreparedStatement ps = conn.prepareStatement("update projetos set nome = ? where id = ?");
        ps.setString(1, "projeto aprendendo sobre rdbms e nosql");
        ps.setInt(2, 1);
        ps.execute();
        ps.close();
    }

    private static void remove(Connection conn) throws SQLException {
        PreparedStatement ps = conn.prepareStatement("delete from projetos where id = ?");
        ps.setInt(1, 4);
        ps.execute();
        ps.close();
    }

    private static void listagem(Connection conn) throws SQLException {
        PreparedStatement ps = conn.prepareStatement("select id, nome from projetos");
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            int id = rs.getInt("id");
            String nome = rs.getString("nome");
            System.out.println(id + "        " + nome);
        }
        ps.close();
    }

    public static void main( String[] args ) throws SQLException {
        Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/db_projetos",
                "root",
                "mysql");


        //insere(conn);
        //remove(conn);
        listagem(conn);
        System.out.println(conn);
    }
}
