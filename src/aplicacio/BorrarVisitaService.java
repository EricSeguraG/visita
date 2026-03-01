package aplicacio;
import domini.IVisitaMedicaRepository;
public class BorrarVisitaService {
    private IVisitaMedicaRepository repo;
    public BorrarVisitaService(IVisitaMedicaRepository repo) { this.repo = repo; }
    public int borrar(int id) throws Exception { return repo.deleteById(id); }
}