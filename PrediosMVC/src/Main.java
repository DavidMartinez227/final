import controlador.ControladorPredios;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import modelo.LectorPredios;
import modelo.ModeloPredios;
import vista.VistaPredios;

public class Main {

    private static final String ARCHIVO_POR_DEFECTO = "predios.csv";

    public static void main(String[] args) {
        Path ruta = Paths.get(args.length > 0 ? args[0] : ARCHIVO_POR_DEFECTO);
        if (!Files.exists(ruta)) {
            ruta = pedirArchivo();
            if (ruta == null) {
                return;
            }
        }
        try {
            ModeloPredios modelo = new ModeloPredios(new LectorPredios().leer(ruta));
            SwingUtilities.invokeLater(() ->
                    new ControladorPredios(modelo, new VistaPredios()).iniciar());
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "No se pudo leer el archivo: " + e.getMessage());
        }
    }

    private static Path pedirArchivo() {
        JFileChooser selector = new JFileChooser();
        selector.setDialogTitle("Seleccione predios.csv");
        return selector.showOpenDialog(null) == JFileChooser.APPROVE_OPTION
                ? selector.getSelectedFile().toPath() : null;
    }
}
