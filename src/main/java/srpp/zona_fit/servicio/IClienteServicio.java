package srpp.zona_fit.servicio;

import java.util.List;
import srpp.zona_fit.modelo.Cliente;

/**
 *
 * @author srpp
 */
public interface IClienteServicio {
    public List<Cliente> listarCliente();
    
    public Cliente buscarClienteId(Integer idCliente);
    
    public void guardarCliente(Cliente cliente);
    
    public void eliminarCliente(Cliente cliente);
}
