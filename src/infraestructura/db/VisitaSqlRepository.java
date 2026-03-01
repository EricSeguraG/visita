package infraestructura.db;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import domini.IVisitaMedicaRepository;
import domini.VisitaMedica;

public class VisitaSqlRepository implements AutoCloseable, IVisitaMedicaRepository {
    private final Connection conn;

    public VisitaSqlRepository() throws SQLException {
        try { Class.forName("com.mysql.cj.jdbc.Driver"); } catch (ClassNotFoundException ignore) {}
        
        // Base de datos del enunciado
        String url = "jdbc:mysql://localhost:3306/C2526_M0486_RA2";
        String user = "root"; // CAMBIAR si es distinto
        String password = "root"; // CAMBIAR si es distinto
        this.conn = DriverManager.getConnection(url, user, password);
    }

    @Override
    public void createTableIfNotExists() throws SQLException {
        // La tabla ya la creas con el script del profesor, pero la dejamos por si acaso.
    }

    @Override
    public int insert(VisitaMedica v) throws SQLException {
        String sql = "INSERT INTO VisitaMedica (nomPacient, nomMetge, data, diagnostic) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, v.getNomPacient());
            ps.setString(2, v.getNomMetge());
            ps.setDate(3, Date.valueOf(v.getData()));
            ps.setString(4, v.getDiagnostic());
            return ps.executeUpdate();
        }
    }

    @Override
    public VisitaMedica findById(int id) throws SQLException {
        String sql = "SELECT * FROM VisitaMedica WHERE IdVisita = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        }
        return null;
    }

    @Override
    public List<VisitaMedica> findAll() throws SQLException {
        List<VisitaMedica> lista = new ArrayList<>();
        String sql = "SELECT * FROM VisitaMedica";
        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) lista.add(mapRow(rs));
        }
        return lista;
    }

    @Override
    public int update(VisitaMedica v) throws SQLException {
        String sql = "UPDATE VisitaMedica SET nomPacient=?, nomMetge=?, data=?, diagnostic=? WHERE IdVisita=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, v.getNomPacient());
            ps.setString(2, v.getNomMetge());
            ps.setDate(3, Date.valueOf(v.getData()));
            ps.setString(4, v.getDiagnostic());
            ps.setInt(5, v.getIdVisita());
            return ps.executeUpdate();
        }
    }

    @Override
    public int deleteById(int id) throws SQLException {
        String sql = "DELETE FROM VisitaMedica WHERE IdVisita = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        }
    }

    private VisitaMedica mapRow(ResultSet rs) throws SQLException {
        return new VisitaMedica(
            rs.getInt("IdVisita"),
            rs.getString("nomPacient"),
            rs.getString("nomMetge"),
            rs.getDate("data").toLocalDate(),
            rs.getString("diagnostic")
        );
    }

    @Override
    public void close() throws Exception { if (conn != null && !conn.isClosed()) conn.close(); }
}