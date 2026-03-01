package aplicacio;
import domini.IVisitaMedicaRepository;
import domini.VisitaMedica;
public class CrearVisitaService {
    private IVisitaMedicaRepository repo;
    public CrearVisitaService(IVisitaMedicaRepository repo) { this.repo = repo; }
    public int insert(VisitaMedica v) throws Exception {
        ValidacionesVisita.validarInsercion(v);
        return repo.insert(v);
    }
}