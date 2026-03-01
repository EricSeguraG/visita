package inicio;

import infraestructura.db.VisitaSqlRepository;
import inteficie.consola.FormVisitaConsola;
import domini.IVisitaMedicaRepository;

public class Main {
    public static void main(String[] args) {
        try {
            // 1. Instanciamos el repositorio que conecta con MySQL
            IVisitaMedicaRepository repo = new VisitaSqlRepository();
            
            // 2. Le pasamos el repositorio a nuestra interfaz de consola
            FormVisitaConsola form = new FormVisitaConsola(repo);
            
            // 3. Arrancamos el menú
            form.menu();
            
        } catch (Exception ex) {
            System.out.println("Error grave en la aplicación: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
}