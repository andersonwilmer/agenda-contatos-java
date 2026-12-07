import com.formdev.flatlaf.FlatLightLaf;
import view.Agenda;

public class Main {
    public static void main(String[] args) {
        FlatLightLaf.setup();
        Agenda janelaPrincipal = new Agenda();
        janelaPrincipal.setVisible(true);
    }
}
