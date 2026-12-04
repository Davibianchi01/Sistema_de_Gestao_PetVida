package br.com.petvida;

import br.com.petvida.view.MainView;
import com.formdev.flatlaf.FlatLightLaf;

import javax.swing.*;
import java.awt.Font;

public class PetVidaMVC {

    public static void main(String[] args) {

        // ativa o tema
        FlatLightLaf.setup();

        // bordas arredondadas
        UIManager.put("Button.arc", 14);
        UIManager.put("Component.arc", 12);
        UIManager.put("TextComponent.arc", 12);

        UIManager.put(
                "defaultFont",
                new Font("Segoe UI", Font.PLAIN, 14)
        );

        // iniciar PetVida
        SwingUtilities.invokeLater(() -> {

            MainView tela = new MainView();
            tela.setVisible(true);

        });
    }
}