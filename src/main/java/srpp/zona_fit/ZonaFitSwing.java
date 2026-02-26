
package srpp.zona_fit;

import com.formdev.flatlaf.FlatDarculaLaf;
import javax.swing.SwingUtilities;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;
import srpp.zona_fit.gui.ZonaFitForma;

/**
 *
 * @author srpp
 */
//@SpringBootApplication
public class ZonaFitSwing {
    public static void main(String[] args) {
        //modo oscuro
        FlatDarculaLaf.setup();
        //instanciar la fabrica de spring
        ConfigurableApplicationContext contextoSpring= new SpringApplicationBuilder(ZonaFitSwing.class)
                .headless(false).web(WebApplicationType.NONE).run(args);
        
        //crear un objeto Swing
        SwingUtilities.invokeLater(()->{
            ZonaFitForma zonaFitForma=contextoSpring.getBean(ZonaFitForma.class);
            zonaFitForma.setVisible(true);
        });
    }
}
