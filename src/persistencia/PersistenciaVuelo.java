package persistencia;

import modelo.Asiento;
import modelo.Vuelo;

import java.util.*;

//ahora mi clase PersistenciaVuelo debe implementar sus propias logicas para los metodos de la interfaz VueloPersistencia
public class PersistenciaVuelo implements IVueloPersistencia {

    //la informacion del vuelo se va almacenar en un hashmap, el hasmap se va llamar "database"
    private final Map<String, Vuelo> dataBaseVuelos = new HashMap<>();


    @Override
    public void save(Vuelo vuelo) {
        //el key del hashmap -> codigoVuelo y el value -> vuelo (objeto)
        dataBaseVuelos.put(vuelo.getCodigoVuelo(), vuelo);
    }


    @Override
    public Vuelo findById(String codigoVuelo) {
        //el metodo debe retornar un optional en este caso valida si optional esta vacio
        //si esta vacio devuelve un empty y asi maenjamos el error de poder devolver un null
        return dataBaseVuelos.values().stream().filter(e -> e.getCodigoVuelo().equals(codigoVuelo)).
                findFirst().orElseThrow(() -> new IllegalArgumentException("No se puedo encontrar al Vuelo.."));
    }

    @Override
    public List<Vuelo> findAll() {
        //devuelve una lista que contiene los valores del hasMap
        /*Pregunta Principal es porque solo se puede devolver store.values y no store
        * */
        return new ArrayList<>(dataBaseVuelos.values());
    }

    //metodo para devorlver directo la lista de Asientos en base al codigo de Vuelos ingresado
    @Override
    public List<Asiento> findListaAsiento(String codigoVuelo) {
        List<Asiento> listaAsientosEncontrada;
        for (Vuelo vuelo : dataBaseVuelos.values()){
            listaAsientosEncontrada = vuelo.getAvion().getListaAsientos();
            return listaAsientosEncontrada;
        }
        return null;
    }
}
