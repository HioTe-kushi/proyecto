
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TestSwing {
    public static void main(String[] args) {
        
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Prueba de Entorno - Semáforos");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(400, 300);
            frame.setLayout(new BorderLayout());

            
            JPanel panelSemaforo = new JPanel();
            panelSemaforo.setBackground(Color.GRAY);
            
            JLabel etiqueta = new JLabel("Estado: Iniciando...", SwingConstants.CENTER);
            etiqueta.setFont(new Font("Arial", Font.BOLD, 20));

            frame.add(etiqueta, BorderLayout.NORTH);
            frame.add(panelSemaforo, BorderLayout.CENTER);

            
            Timer timer = new Timer(1000, new ActionListener() {
                private int estado = 0;
                @Override
                public void actionPerformed(ActionEvent e) {
                    switch (estado) {
                        case 0 -> { 
                            panelSemaforo.setBackground(Color.RED); 
                            etiqueta.setText("ALTO (Rojo)"); 
                            estado = 1; 
                        }
                        case 1 -> { 
                            panelSemaforo.setBackground(Color.GREEN); 
                            etiqueta.setText("SIGA (Verde)"); 
                            estado = 0; 
                        }
                    }
                }
            });

            JButton btnIniciar = new JButton("Probar Animación");
            btnIniciar.addActionListener(e -> timer.start());
            
            frame.add(btnIniciar, BorderLayout.SOUTH);
            frame.setLocationRelativeTo(null); // Centrar en pantalla
            frame.setVisible(true);
        });
    }
}