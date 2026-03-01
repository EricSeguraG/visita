package domini;

import java.time.LocalDate;

public class VisitaMedica {
    private Integer idVisita;
    private String nomPacient;
    private String nomMetge;
    private LocalDate data;
    private String diagnostic;

    public VisitaMedica(Integer idVisita, String nomPacient, String nomMetge, LocalDate data, String diagnostic) {
        this.idVisita = idVisita;
        this.nomPacient = nomPacient;
        this.nomMetge = nomMetge;
        this.data = data;
        this.diagnostic = diagnostic;
    }

    public VisitaMedica(String nomPacient, String nomMetge, LocalDate data, String diagnostic) {
        this(null, nomPacient, nomMetge, data, diagnostic);
    }

    public Integer getIdVisita() { return idVisita; }
    public void setIdVisita(Integer idVisita) { this.idVisita = idVisita; }
    public String getNomPacient() { return nomPacient; }
    public String getNomMetge() { return nomMetge; }
    public LocalDate getData() { return data; }
    public String getDiagnostic() { return diagnostic; }

    @Override
    public String toString() {
        return "VisitaMedica [idVisita=" + idVisita + ", nomPacient=" + nomPacient + 
               ", nomMetge=" + nomMetge + ", data=" + data + ", diagnostic=" + diagnostic + "]";
    }
}