package presentacion;

import javax.swing.*;
import java.awt.*;

public class VistaDeEntrada extends JFrame {
    public JPanel JPanelPrincipal;
    private JList ListaVuelosDestino;
    private JLabel JLabelIngresarDestino;
    private JTextField TxtIngresarDestino;
    private JList ListaVuelosCompleta;
    private JTextField TxtIngresarCodigoVuelo;
    private JList ListaAsientosDeVuelo;
    private JTextField TxtIngresarNumeroAsiento;
    private JButton BtnConfirmar;

    public VistaDeEntrada(){
        setMinimumSize(new Dimension(500,500));
        setVisible(true);

    }



}
