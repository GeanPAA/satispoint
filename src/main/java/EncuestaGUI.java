import javax.swing.*;
import java.awt.*;

public class EncuestaGUI extends JFrame {

    private JComboBox<String> cmbMozos;

    public EncuestaGUI(){

        setTitle("Encuesta Restaurante");
        setSize(400,300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5,1,10,10));

        cmbMozos = new JComboBox<>();

        cmbMozos.addItem("1 - Juan");
        cmbMozos.addItem("2 - Pedro");
        cmbMozos.addItem("3 - Maria");

        JButton btnFeliz =
                new JButton("😀 Excelente");

        JButton btnNormal =
                new JButton("😐 Regular");

        JButton btnTriste =
                new JButton("😞 Mala");

        btnFeliz.addActionListener(
                e -> registrarVoto(":)")
        );

        btnNormal.addActionListener(
                e -> registrarVoto(":|")
        );

        btnTriste.addActionListener(
                e -> registrarVoto(":(")
        );

        panel.add(new JLabel("Seleccione Mozo"));
        panel.add(cmbMozos);
        panel.add(btnFeliz);
        panel.add(btnNormal);
        panel.add(btnTriste);

        add(panel);

    }

    private void registrarVoto(String calificacion){

        String seleccionado =
                cmbMozos.getSelectedItem().toString();

        int id =
                Integer.parseInt(
                        seleccionado.split(" - ")[0]
                );

        Database.guardarVoto(
                id,
                calificacion
        );

        JOptionPane.showMessageDialog(
                this,
                "✅ Voto registrado"
        );

    }

}