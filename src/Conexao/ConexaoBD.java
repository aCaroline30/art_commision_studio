package Conexao;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConexaoBD {

    final static String NOME_DO_BANCO = "art_commission_studio";

    public static Connection conectar() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String url = "jdbc:mysql://localhost/" + NOME_DO_BANCO;
            return DriverManager.getConnection(url, "root", "");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}