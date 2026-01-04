package persistencia;

import modelo.Reserva;

import java.util.List;
import java.util.Optional;

public interface IReservaPersistencia {

    //metodo recibira una reserva (Entity) y lo almacenera en la base de datos, este caso el hashMap
    Reserva save(Reserva reserva);

    Optional<Reserva> findById(String codigoReserva);
    List<Reserva> finAll();
    void delete(String codigoReserva);
    List<Reserva> findByDocumentoPasajero(String documento);


}
