package aplicacio;
import domini.VisitaMedica;

public class ValidacionesVisita {
    public static void validarInsercion(VisitaMedica v) throws Exception {
        if (v.getIdVisita() != null && v.getIdVisita() > 0) {
            throw new Exception("En una inserción, el Id debe ser nulo o 0");
        }
        validacionActualizacion(v);
    }

    public static void validarModificacion(VisitaMedica v) throws Exception {
        if (v.getIdVisita() == null || v.getIdVisita() <= 0) {
            throw new Exception("En una modificación, el Id debe ser mayor a 0");
        }
        validacionActualizacion(v);
    }

    public static void validacionActualizacion(VisitaMedica v) throws Exception {
        if (v.getNomPacient() == null || v.getNomPacient().isEmpty()) {
            throw new Exception("El nombre del paciente debe estar informado");
        }
        if (v.getNomMetge() == null || v.getNomMetge().isEmpty()) {
            throw new Exception("El nombre del médico debe estar informado");
        }
        if (v.getData() == null) {
            throw new Exception("La fecha debe estar informada");
        }
    }
}