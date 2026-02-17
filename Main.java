import controller.*;
import model.*;
import view.ClinicView;

public class Main {

    public static void main(String[] args) {
        // Iniciar la interfaz de línea de comandos
        ClinicView clinicView = new ClinicView();
        
        // Mostrar menú principal
        clinicView.displayMainMenu();
    }
}
