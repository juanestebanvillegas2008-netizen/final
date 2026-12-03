import controlador.ControladorPredios;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import modelo.RepositorioPredios;
import vista.VistaPredios;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::arrancar);
    }

    private static void arrancar() {
        Path archivo = ubicarArchivo();
        if (archivo == null) {
            return;
        }
        RepositorioPredios repositorio = new RepositorioPredios();
        try {
            repositorio.cargar(archivo);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "No se pudo leer el archivo: " + e.getMessage());
            return;
        }
        new ControladorPredios(repositorio, new VistaPredios()).iniciar();
    }

    /** Busca predios.csv en la carpeta del proyecto; si no está, deja elegirlo. */
    private static Path ubicarArchivo() {
        Path porDefecto = Path.of("predios.csv");
        if (Files.exists(porDefecto)) {
            return porDefecto;
        }
        JFileChooser selector = new JFileChooser(".");
        selector.setDialogTitle("Seleccione predios.csv");
        return selector.showOpenDialog(null) == JFileChooser.APPROVE_OPTION
                ? selector.getSelectedFile().toPath() : null;
    }
}