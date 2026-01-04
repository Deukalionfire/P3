package persistencia;

import modelo.Reserva;

import java.util.*;
import java.util.stream.Collectors;

public class PersistenciaReserva implements IReservaPersistencia {

    //toda la informacion se va administrar a un hashmap
    private final Map<String,Reserva> dataBaseReservas = new HashMap<>();


    @Override
    public Reserva save(Reserva reserva) {
        dataBaseReservas.put(reserva.getCodigoReserva(), reserva);
        return reserva;
    }

    @Override
    public Optional<Reserva> findById(String codigoReserva) {
        return Optional.ofNullable(dataBaseReservas.get(codigoReserva));
    }

    @Override
    public List<Reserva> finAll() {
        return new ArrayList<>(dataBaseReservas.values());
    }

    @Override
    public void delete(String codigoReserva) {
        dataBaseReservas.remove(codigoReserva);
    }

    @Override
    public List<Reserva> findByDocumentoPasajero(String documento) {
        return dataBaseReservas.values().stream().filter(a
                -> a.getPasajero().getDocumento().equals(documento)).collect(Collectors.toList());
    }


}
