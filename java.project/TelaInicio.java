import javax.swing.*;
import java.awt.*;

public class TelaInicio {
    public TelaInicio(Jogador jogador) {
        JFrame frame = new JFrame("Clima");
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setBackground(new Color(255, 245, 238));

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(255, 245, 238));

        JLabel label = new JLabel("Adivinhação de Gases Poluentes");
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        label.setFont(new Font("Arial", Font.BOLD, 28));

        JPanel nomePanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        nomePanel.setBackground(new Color(255, 245, 238));

        JLabel nomeLabel = new JLabel("Digite seu nome/apelido:");
        JTextField nomeField = new JTextField(20);

        nomePanel.add(nomeLabel);
        nomePanel.add(nomeField);

        JButton botaoConfirmar = new JButton("Confirmar cadastro");
        botaoConfirmar.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton botaoIniciar = new JButton("Vamos Nessa!");
        botaoIniciar.setAlignmentX(Component.CENTER_ALIGNMENT);
        botaoIniciar.setEnabled(false); // Desabilita até confirmar o nome

        botaoConfirmar.addActionListener(e -> {
            String nome = nomeField.getText().trim();
            if (!nome.isEmpty()) {
                jogador.setNome(nome);
                JOptionPane.showMessageDialog(frame, "Bem-vindo, " + nome + "!");
                botaoIniciar.setEnabled(true);
            } else {
                JOptionPane.showMessageDialog(frame, "Por favor, digite um nome!");
            }
        });

        botaoIniciar.addActionListener(e -> {
            frame.dispose(); // Fecha essa janela
            new TelaJogo(jogador); // Abre o jogo
        });

        panel.add(Box.createVerticalStrut(20));
        panel.add(label);
        panel.add(Box.createVerticalStrut(20));
        panel.add(nomePanel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(botaoConfirmar);
        panel.add(Box.createVerticalStrut(10));
        panel.add(botaoIniciar);

        frame.add(panel);
        frame.setVisible(true);
    }
}