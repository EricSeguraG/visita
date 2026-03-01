package aplicacio;
import java.util.List;
import domini.IVisitaMedicaRepository;
import domini.VisitaMedica;
public class ListarVisitaService {
    private IVisitaMedicaRepository repo;
    public ListarVisitaService(IVisitaMedicaRepository repo) { this.repo = repo; }
    public List<VisitaMedica> getAll() throws Exception { return repo.findAll(); }
}