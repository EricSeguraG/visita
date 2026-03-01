package aplicacio;
import domini.IVisitaMedicaRepository;
import domini.VisitaMedica;
public class BuscarPorIdVisitaService {
    private IVisitaMedicaRepository repo;
    public BuscarPorIdVisitaService(IVisitaMedicaRepository repo) { this.repo = repo; }
    public VisitaMedica getById(int id) throws Exception { return repo.findById(id); }
}