package br.com.petvida.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoMySQL {

    private static final String URL =
            "jdbc:mysql://localhost:3306/petvida";

    public static Connection conectar() throws SQLException {

        String usuario = System.getenv("PETVIDA_DB_USER");
        String senha = System.getenv("PETVIDA_DB_PASSWORD");

        if (usuario == null || usuario.isBlank()) {
            usuario = "root";
        }

        if (senha == null) {
            senha = "";
        }

        return DriverManager.getConnection(URL, usuario, senha);
    }
}