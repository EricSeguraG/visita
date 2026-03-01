package inteficie.consola;

import java.time.LocalDate;
import java.util.List;

import aplicacio.BorrarVisitaService;
import aplicacio.BuscarPorIdVisitaService;
import aplicacio.CrearVisitaService;
import aplicacio.ListarVisitaService;
import aplicacio.ModificarVisitaService;
import domini.IVisitaMedicaRepository;
import domini.VisitaMedica;

public class FormVisitaConsola {

    private BorrarVisitaService borrarVisitaService;
    private BuscarPorIdVisitaService buscarPorIdVisitaService;
    private CrearVisitaService crearVisitaService;
    private ListarVisitaService listarVisitaService;
    private ModificarVisitaService modificarVisitaService;

    public FormVisitaConsola(IVisitaMedicaRepository iVisitaRepository) {
        borrarVisitaService = new BorrarVisitaService(iVisitaRepository);
        buscarPorIdVisitaService = new BuscarPorIdVisitaService(iVisitaRepository);
        crearVisitaService = new CrearVisitaService(iVisitaRepository);
        listarVisitaService = new ListarVisitaService(iVisitaRepository);
        modificarVisitaService = new ModificarVisitaService(iVisitaRepository);
    }

    public void menu() {
        int opcion = -1;
        while (opcion != 0) {
            opcion = FormUtilsConsola.getEntero(getMenu());
            switch (opcion) {
                case 0:
                    FormUtilsConsola.mostrarMensaje("Saliendo del programa...");
                    break;
                case 1:
                    listarVisitas();
                    break;
                case 2:
                    buscarPorId();
                    break;
                case 3:
                    insertarVisita();
                    break;
                case 4:
                    modificarVisita();
                    break;
                case 5:
                    borrarVisita();
                    break;
                default:
                    FormUtilsConsola.mostrarError("Opción incorrecta");
            }
        }
    }

    private String getMenu() {
        StringBuilder sbMenu = new StringBuilder();
        sbMenu.append("\n--- GESTIÓN DE VISITAS MÉDICAS ---\n");
        sbMenu.append("1. Listar visitas\n");
        sbMenu.append("2. Buscar visita por Id\n");
        sbMenu.append("3. Insertar visita\n");
        sbMenu.append("4. Modificar visita\n");
        sbMenu.append("5. Borrar visita\n");
        sbMenu.append("0. Salir\n");
        sbMenu.append("Opción:");
        return sbMenu.toString();
    }

    private void listarVisitas() {
        FormUtilsConsola.mostrarMensaje("---- Listado de Visitas ----");
        try {
            List<VisitaMedica> lista = listarVisitaService.getAll();
            if (lista.isEmpty()) {
                FormUtilsConsola.mostrarMensaje("No hay visitas registradas.");
            } else {
                for (VisitaMedica v : lista) {
                    mostrarVisita(v);
                }
            }
        } catch (Exception e) {
            FormUtilsConsola.mostrarError(e.getMessage());
        }
    }

    private void buscarPorId() {
        FormUtilsConsola.mostrarMensaje("---- Buscar Visita por Id ----");
        int id = pedirId("Id Visita: ");
        try {
            VisitaMedica v = buscarPorIdVisitaService.getById(id);
            if (v != null) {
                mostrarVisita(v);
            } else {
                FormUtilsConsola.mostrarMensaje("No se encontró ninguna visita con ese Id.");
            }
        } catch (Exception e) {
            FormUtilsConsola.mostrarError(e.getMessage());
        }
    }

    private void insertarVisita() {
        FormUtilsConsola.mostrarMensaje("---- Insertar Nueva Visita ----");
        VisitaMedica v = getVisita(false);
        try {
            int rowsAffected = crearVisitaService.insert(v);
            FormUtilsConsola.mostrarMensaje("Visitas insertadas: " + rowsAffected);
        } catch (Exception e) {
            FormUtilsConsola.mostrarError(e.getMessage());
        }
    }

    private void modificarVisita() {
        FormUtilsConsola.mostrarMensaje("---- Modificar Visita ----");
        VisitaMedica v = getVisita(true);
        try {
            int rowsAffected = modificarVisitaService.update(v);
            if (rowsAffected > 0) {
                FormUtilsConsola.mostrarMensaje("Visitas modificadas: " + rowsAffected);
            } else {
                FormUtilsConsola.mostrarMensaje("No se pudo modificar. ¿Existe el Id?");
            }
        } catch (Exception e) {
            FormUtilsConsola.mostrarError(e.getMessage());
        }
    }

    private void borrarVisita() {
        FormUtilsConsola.mostrarMensaje("---- Borrar Visita ----");
        int id = pedirId("Id Visita a borrar: ");
        try {
            int rowsAffected = borrarVisitaService.borrar(id);
            FormUtilsConsola.mostrarMensaje("Visitas eliminadas: " + rowsAffected);
        } catch (Exception e) {
            FormUtilsConsola.mostrarError(e.getMessage());
        }
    }

    // --- Métodos Auxiliares ---

    private VisitaMedica getVisita(boolean pideId) {
        Integer id = null;
        if (pideId) {
            id = pedirId("Id Visita a modificar: ");
        }
        
        String nomPacient = FormUtilsConsola.getCadena("Nombre del paciente: ");
        String nomMetge = FormUtilsConsola.getCadena("Nombre del médico: ");
        LocalDate data = pedirFecha();
        String diagnostic = FormUtilsConsola.getCadena("Diagnóstico: ");

        return new VisitaMedica(id, nomPacient, nomMetge, data, diagnostic);
    }

    private int pedirId(String mensaje) {
        return FormUtilsConsola.getEntero(mensaje);
    }

    private LocalDate pedirFecha() {
        while (true) {
            String fechaStr = FormUtilsConsola.getCadena("Fecha de la visita (Formato YYYY-MM-DD): ");
            try {
                return LocalDate.parse(fechaStr);
            } catch (Exception e) {
                FormUtilsConsola.mostrarError("Formato de fecha incorrecto. Debe ser YYYY-MM-DD (Ejemplo: 2023-10-25).");
            }
        }
    }

    private void mostrarVisita(VisitaMedica v) {
        if (v != null) {
            FormUtilsConsola.mostrarMensaje(v.toString());
        }
    }
}