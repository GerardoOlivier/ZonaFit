
package srpp.zona_fit.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import srpp.zona_fit.modelo.Cliente;

/**
 *
 * @author srpp
 */
public interface ClienteRepositorio extends JpaRepository<Cliente,Integer>{
    
}
