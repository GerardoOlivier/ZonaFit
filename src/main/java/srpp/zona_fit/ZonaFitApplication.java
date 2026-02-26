package srpp.zona_fit;

import java.util.List;
import java.util.Scanner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import srpp.zona_fit.modelo.Cliente;
import srpp.zona_fit.servicio.IClienteServicio;

//@SpringBootApplication
public class ZonaFitApplication implements CommandLineRunner{

    @Autowired
    private IClienteServicio clienteServicio;
    private static final Logger logger= LoggerFactory.getLogger(ZonaFitApplication.class);
    
    public static void main(String[] args) {
        logger.info("Iniciando la Aplicacion");
        //levantar la fabrica de Spring
        SpringApplication.run(ZonaFitApplication.class, args);
        logger.info("Aplicacion Finalizada");
        
        
    }

    @Override
    public void run(String... args) throws Exception {
        boolean continuar=true;
        var sc = new Scanner(System.in);
        while (continuar) {            
            logger.info("\n\t*******Aplicacion ZonaFit*******");
            try {                
                mostrarMenu(logger);
                var opcion=Integer.parseInt(sc.nextLine());
                continuar=ejecutarOpcion(opcion,logger,sc);
            } catch (Exception e) {
                logger.info("Error: "+e.getMessage());
            }
        }
    }

    private void mostrarMenu(Logger logger) {
        logger.info("\n\t**********Menu Zonafit***********\n"
                + "1. Listar Clientes\n"
                + "2. Agregar Cliente \n"
                + "3. Buscar Cliente \n"
                + "4. Eliminar Cliente\n"
                + "5. Modificar Cliente\n"                
                + "0. Salir\n"
                + "Introduce opcion:");
    }

    private boolean ejecutarOpcion(int opcion,Logger logger, Scanner sc) {
        switch (opcion) {
            case 1:                                
                List<Cliente> clientes=clienteServicio.listarCliente();
                clientes.forEach(cliente->logger.info(cliente.toString()+"\n"));
                break;
            case 2:
                logger.info("Nombre:");
                var nombre=sc.nextLine();
                logger.info("Apellido:");
                var apellido=sc.nextLine();
                logger.info("Membresia:");
                var membresia=Integer.parseInt(sc.nextLine());
                var clienteGuardar=new Cliente();
                clienteGuardar.setNombre(nombre);
                clienteGuardar.setApellido(apellido);
                clienteGuardar.setMembresia(membresia);                
                clienteServicio.guardarCliente(clienteGuardar);
                logger.info("Cliente Agregado:"+clienteGuardar+"\n");
                break;
            case 3:
                logger.info("Buscar ID:");
                var idCliente=Integer.parseInt(sc.nextLine());
                var clienteEncontado=clienteServicio.buscarClienteId(idCliente);
                if(clienteEncontado==null){
                    logger.info("\nCliente no encontrado\n");
                }else{
                    logger.info("\n"+clienteEncontado.toString()+"\n");
                }
                break;
            case 4:
                logger.info("\nID cliente:");
                idCliente=Integer.parseInt(sc.nextLine());
                Cliente cliente=clienteServicio.buscarClienteId(idCliente);
                if(cliente!=null){
                    clienteServicio.eliminarCliente(cliente);
                    logger.info("Cliente eliminado");
                }else{
                    logger.info("Cliente no encontrado");
                }
                break;
            case 5:
                logger.info("\nID cliente:");
                idCliente=Integer.parseInt(sc.nextLine());
                cliente=clienteServicio.buscarClienteId(idCliente);
                if (cliente!=null) {
                    logger.info("Nombre");
                    nombre=sc.nextLine();
                    logger.info("Apellido:");
                    apellido=sc.nextLine();
                    logger.info("Membresia:");
                    membresia=Integer.parseInt(sc.nextLine());
                    cliente.setNombre(nombre);
                    cliente.setApellido(apellido);
                    cliente.setMembresia(membresia);
                    clienteServicio.guardarCliente(cliente);
                    logger.info("Cliente modificado:"+cliente);
                }else{
                    logger.info("Cliente no encontrado:"+cliente);
                }
                break;
            case 0:
                logger.info("Salir");
                return false;
            default:
                logger.info("Opcion no valida");
        }
        return true;
    }

}
