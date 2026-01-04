package negocio;

import dto.ReservaViewModel;
import dto.ReservaDTO;
import dto.VueloDTO;
import dto.VueloViewModel;
import modelo.Reserva;
import modelo.Vuelo;

import java.util.List;

//usamos una interfaz para poder definir contratos que despues cada clase debe usar pero debera implementar sus propios metodos
public interface InterfaceReservaNegocio {

    //dada la arquitectura estrictaAca debe haber dos metodos de mapeo para los DTO's de salida y entrada
    //Mapeo de ENTITY -> DTO salida (Reserva -> ReservaViewModel)
    ReservaViewModel mapeoEntityAViewModel (Reserva reserva);
    //Mapeo de DTO entrada -> ENTITY (Reserva DTO -> Reserva)
    Reserva mapeoDTOEntradaAEntity (ReservaDTO reservaDTO);
    //Mapeo de  ENTITY -> DTO salida (Vuelo -> VueloViewModel)
    VueloViewModel mapeoEntityAViewModel(Vuelo vuelo);
    //Mapeo de DTO entrada -> ENTITY (VueloDTO -> Vuelo)
    Vuelo mapeoDTOEntradaAEntity(VueloDTO vueloDTO);

    //METODOS PARA LA ENTRADA DE INFORMACION
    //un metodo para crear una reserva que devuelve una clase de tipo reserva
    void crearReserva(ReservaDTO reservaDTO);
    //para cancelar una reserva en base al codigoDeReserva, debe devolver una lista de Reservas de ese Pasajero..
    void cancelarReserva(String codigoReservaDTO);
    List<ReservaDTO> listarReservaDTO();

    void guardarVuelo(Vuelo vuelo);

    //METODOS PARA LA SALIDA DE INFORMACION

    List<VueloDTO> mostrarAsientosVuelo(String codigoVuelo);
    List<VueloDTO> listarVuelos();
    List<Reserva> listarReservas();
    //para mi creacion de vuelos por defecto tenemos un metodo void que los creara
    void dataSeedVuelos();

}
