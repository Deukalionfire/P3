import negocio.NegocioReserva;
import persistencia.PersistenciaReserva;
import persistencia.PersistenciaVuelo;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        PersistenciaReserva persistenciaReserva = new PersistenciaReserva();
        PersistenciaVuelo persistenciaVuelo = new PersistenciaVuelo();
        NegocioReserva negocioVuelo = new NegocioReserva(persistenciaVuelo,persistenciaReserva);
        negocioVuelo.dataSeedVuelos();
        //SwingUtilities.invokeLater?

    }
}