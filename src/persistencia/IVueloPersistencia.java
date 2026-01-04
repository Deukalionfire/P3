package persistencia;

import modelo.Asiento;
import modelo.Vuelo;

import java.util.List;
import java.util.Optional;

//los metodos en la interfaz no tiene cuerpo y el modifcador public es redundante
// ya que en si cualquier clase puede implemtar dicha intefaz

public interface IVueloPersistencia {

    //cualquier clase que implemente la interfaz VueloPersistencia debe implementar su propia forma de save
    void save(Vuelo vuelo);
    //para ver la lista de asientos disponibles de cada vuelo puedo devolver la lista de asientos directo
    List<Asiento> findListaAsiento(String codigoVuelo);
    Vuelo findById(String codigoVuelo);
    List<Vuelo> findAll();
}
