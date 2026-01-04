package negocio;

import dto.ReservaViewModel;
import dto.ReservaDTO;
import dto.VueloDTO;
import dto.VueloViewModel;
import modelo.*;
import persistencia.IReservaPersistencia;
import persistencia.IVueloPersistencia;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;


public class NegocioReserva implements InterfaceReservaNegocio {

    private final IVueloPersistencia persistenciaVuelo;
    private final IReservaPersistencia persistenciaReserva;
    private static int idPasajero = 0;

    //constructores


    public NegocioReserva(IVueloPersistencia persistenciaVuelo, IReservaPersistencia persistenciaReserva) {
        this.persistenciaVuelo = persistenciaVuelo;
        this.persistenciaReserva = persistenciaReserva;
    }


    @Override
    public ReservaViewModel mapeoEntityAViewModel(Reserva reserva) {
        return new ReservaViewModel(reserva.getPasajero().getDocumento(),reserva.getPasajero().getNombreCompleto(),reserva.getPasajero().getNacionalidad(),reserva.getVuelo().getCodigoVuelo(),reserva.getAsiento().getNumeroAsiento());
    }

    @Override
    public Reserva mapeoDTOEntradaAEntity(ReservaDTO reservaDTO) {
        return new Reserva(reservaDTO.getCodigoReserva(), reservaDTO.getPasajero(),reservaDTO.getAsiento(), reservaDTO.getVuelo());
    }

    @Override
    public VueloViewModel mapeoEntityAViewModel(Vuelo vuelo) {
        return new VueloViewModel(vuelo.getCodigoVuelo(), vuelo.getFechaPartida(),vuelo.getFechaLlegada()
                                    , vuelo.getHoraPartida(), vuelo.getHoraLlegada(), vuelo.getLugarPartida()
                                    , vuelo.getLugarLlegada(), vuelo.getAvion());
    }

    @Override
    public Vuelo mapeoDTOEntradaAEntity(VueloDTO vueloDTO) {
        return new Vuelo(vueloDTO.getCodigoVuelo(), vueloDTO.getFechaPartida(),vueloDTO.getFechaLlegada(), vueloDTO.getHoraPartida()
                            , vueloDTO.getHoraLlegada(), vueloDTO.getLugarPartida(), vueloDTO.getLugarLlegada(), vueloDTO.getAvion());
    }

    //Crear la reserva de vuelo me devulve una reserva pero esta debe ser el DTO
    @Override
    public void crearReserva(ReservaDTO reservaDTO){

        //1.El NEGOCIO no confia en la entrada de datos y trabaja en las ENTIDADES..

        //a) buscar el vuelo, para eso llama a la capa de persistencia DAO, ya que los vuelos ya estan creados
        Vuelo vuelo = persistenciaVuelo.findById(reservaDTO.getCodigoVuelo());

        //b)Buscar el asiento en ese vuelo
        Asiento asiento = vuelo.getAvion().getListaAsientos().stream().filter(a -> a.getNumeroAsiento() == reservaDTO.getNumeroAsiento())
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Asiento N: " + reservaDTO.getNumeroAsiento() + "No encontrado"));

        //c) una vez encontrado el asiento valido el estado del mismo
        if (asiento.getEstadoAsiento() == EstadoAsiento.OCUPADO) {
            throw new IllegalArgumentException("El asiento n: " + reservaDTO.getNumeroAsiento()+ "esta OCUPADO");
        }

        //d) creamos la entidad del Pasajero, es creada y gestionada aca no en la capa de PRESENTACION
        String codigoReserva = UUID.randomUUID().toString().substring(0, 8); //generacion de codigo unico dentro de un rango de 0-8
        Pasajero pasajero = new Pasajero(idPasajero, reservaDTO.getNombrePasajero(), reservaDTO.getCedulaPasajero(), reservaDTO.getNacionalidad());
        idPasajero++;

        //e) ocupar el asiento logica de negocio
        asiento.ocupar();

        //2.MAPEAR A ENTIDAD Y PERSISTIR
        Reserva reservaEntity = new Reserva(codigoReserva,pasajero,asiento,vuelo);
        mapeoDTOEntradaAEntity(reservaDTO);
        Reserva reservaSaved = persistenciaReserva.save(reservaEntity);

        //3.MAPEAR DTO DE SALIDA Y RETORNAR
    }

    public void cancelarReserva(String codigoReserva){
        Optional<Reserva> optionalReserva = persistenciaReserva.findById(codigoReserva);
        if (!optionalReserva.isPresent()) throw new IllegalArgumentException("Reserva n: " +codigoReserva+ " no encontrada");

        //si se encuentra la reserva y no me devuelve un nulo podemos eliminar la reserva
        Reserva reserva = optionalReserva.get(); //al poner el metodo get estamos diciendo que me de lo que contiene el optional

        //liberamos el asiento
        reserva.getAsiento().liberar();
        //eliminamos en nuestra capa de persistencia la reserva que se alla en la estructura de datos
        persistenciaReserva.delete(codigoReserva);

    }

    @Override
    public List<ReservaDTO> listarReservaDTO() {
        return List.of();
    }

    //listar las reservas
    public List<Reserva> listarReservas(){
        return persistenciaReserva.finAll();
    }

    //listar las reservas por pasajero
    public List<Reserva> listarPorPasajero(String documento){
        return persistenciaReserva.findByDocumentoPasajero(documento);
    }

    @Override
    public void guardarVuelo(Vuelo vuelo){
        persistenciaVuelo.save(vuelo);
    }

    @Override
    public List<VueloDTO> listarVuelos(){
        //obtener la entidad desde el DAO
        List<Vuelo> vueloList = persistenciaVuelo.findAll();

        //Mapear las entidades desde la lista usando la api stream.
        return vueloList.stream().map(
                vuelo -> new VueloDTO(vuelo.getCodigoVuelo(),
                                             vuelo.getFechaPartida(),
                                             vuelo.getFechaLlegada(),
                                             vuelo.getHoraPartida(),
                                             vuelo.getHoraLlegada(),
                                             vuelo.getLugarPartida(),
                                             vuelo.getLugarLlegada()
                                             )).collect(Collectors.toList());
    }

    @Override
    public Vuelo mostrarAsientosVuelo(String codigoVuelo){
        return persistenciaVuelo.findById(codigoVuelo);
    }

    //el metodo dataSeedVuelos contendra la logica para inicializar la lista de vuelos disponibles para la app
    @Override
    public void dataSeedVuelos(){
        //crear aviones y los asientos
        Avion a1 = new Avion(1001, "Boeing 737",5);
        List<Asiento> asientoList = new ArrayList<>();
        //llenamos la lista de asientos
        for (int i=0 ; i < a1.getCapacidad() ;i++ ){
            String clase = (i <= 3) ? "Economy" : "Business";
            asientoList.add(new Asiento(i,clase));
        }
        //metemos la lista de los asientos dentro del avion
        a1.setListaAsientos(asientoList);
        //creamos el vuelo
        Vuelo v1 =  new Vuelo("001", LocalDate.of(2025,10,20),LocalDate.of(2025,10,21),
                LocalTime.of(12,10),LocalTime.of(16,45),"Quito", "Panama",a1);


        ////////////////////////////////////////////////////////////////////////
        Avion a2 = new Avion(1001, "Boeing 464",20);
        List<Asiento> asientoList1 = new ArrayList<>();

        //llenamos la lista creada
        for (int i=0 ; i < a2.getCapacidad() ;i++ ){
            String clase = (i <= 3) ? "Economy" : "Business";
            asientoList1.add(new Asiento(i,clase));
        }
        //metemos la lista de los asientos dentro del avion
        a2.setListaAsientos(asientoList1);

        //creamos el vuelo
        Vuelo v2 =  new Vuelo("002", LocalDate.of(2025,12,24),LocalDate.of(2025,12,25),
                LocalTime.of(12,10),LocalTime.of(16,45),"Panama", "NuevaYork",a1);

        ///////////////////////////////////////////////////////////////////////
        Avion a3 = new Avion(1002, "Boeing 778",20);
        List<Asiento> asientoList2 = new ArrayList<>();

        //llenamos la lista creada
        for (int i=0 ; i < a3.getCapacidad() ;i++ ){
            String clase = (i <= 3) ? "Economy" : "Business";
            asientoList2.add(new Asiento(i,clase));
        }
        //metemos la lista de los asientos dentro del avion
        a3.setListaAsientos(asientoList2);

        //creamos el vuelo
        Vuelo v3 =  new Vuelo("003", LocalDate.of(2025,10,20),LocalDate.of(2025,10,21),
                LocalTime.of(12,10),LocalTime.of(16,45),"Panama", "New York",a1);

        //al final conectamos con la capa de negocio y llamamos al metodo para guardar esta inf
        guardarVuelo(v1);
        guardarVuelo(v2);
        guardarVuelo(v3);
    }

}
