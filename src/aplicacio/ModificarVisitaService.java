package aplicacio;
import domini.IVisitaMedicaRepository;
import domini.VisitaMedica;
public class ModificarVisitaService {
    private IVisitaMedicaRepository repo;
    public ModificarVisitaService(IVisitaMedicaRepository repo) { this.repo = repo; }
    public int update(VisitaMedica v) throws Exception {
        ValidacionesVisita.validarModificacion(v);
        return repo.update(v);
    }
}