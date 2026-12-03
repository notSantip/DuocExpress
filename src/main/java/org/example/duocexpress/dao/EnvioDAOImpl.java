package org.example.duocexpress.dao;

import org.example.duocexpress.conexion.ConexionBD;
import org.example.duocexpress.model.Envio;
import org.example.duocexpress.model.Liviano;
import org.example.duocexpress.model.Pesado;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EnvioDAOImpl implements EnvioDAO {
    private static final int TIPO_LIVIANO = 1;
    private static final int TIPO_PESADO = 2;

    @Override
    public List<Envio> obtenerTodos() throws PersistenciaException {
        String sql = """
                    SELECT id, id_tipo, costo_base, peso, largo, ancho, codigo, estado,
                    nivel_prioridad, retiro_en_tienda, costo_por_kg, requiere_maquina
                    FROM envio
                """;

        List<Envio> lista = new ArrayList<>();
        try(Connection conn = ConexionBD.getConnetcion();
            PreparedStatement ps = conn.prepareCall(sql);
            ResultSet rs = ps.executeQuery()){
            while(rs.next()){
                int id = rs.getInt("id");
                int idTipo = rs.getInt("id_tipo");
                int costoBase = rs.getInt("costo_base");
                double peso = rs.getDouble("peso");
                double largo = rs.getDouble("largo");
                double ancho = rs.getDouble("ancho");
                String codigo = rs.getString("codigo");
                String estado = rs.getString("estado");

                Envio envio;
                if(idTipo == TIPO_LIVIANO){
                    envio = new Liviano(
                            costoBase,
                            peso,
                            largo,
                            ancho,
                            codigo,
                            estado,
                            rs.getInt("nivel_prioridad"),
                            rs.getBoolean("retiro_en_tienda")
                    );
                } else{
                    envio = new Pesado(
                            costoBase,
                            peso,
                            largo,
                            ancho,
                            codigo,
                            estado,
                            rs.getInt("costo_por_kg"),
                            rs.getBoolean("requiere_maquina")
                    );
                }
                envio.setId(id);
                lista.add(envio);
            }
            return lista;
        } catch (SQLException e){
            throw new PersistenciaException("No fue posible obtener los envios de la base de datos.", e);
        }
    }

    @Override
    public void insertar(Envio envio) throws PersistenciaException {
        String sql = """
                    INSERT INTO envio(id_tipo, costo_base, peso, largo, ancho, codigo,
                    estado, nivel_prioridad, retiro_en_tienda, costo_por_kg, requiere_maquina)
                    VALUES(?,?,?,?,?,?,?,?,?,?,?)
                """;

        try(Connection conn = ConexionBD.getConnetcion();
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
            if (envio instanceof Liviano liviano){
                ps.setInt(1, TIPO_LIVIANO);
                ps.setInt(2, liviano.getCostoBase());
                ps.setDouble(3, liviano.getPeso());
                ps.setDouble(4, liviano.getLargo());
                ps.setDouble(5, liviano.getAncho());
                ps.setString(6, liviano.getCodigo());
                ps.setString(7, liviano.getEstado());
                ps.setInt(8, liviano.getNivelPrioridad());
                ps.setBoolean(9, liviano.isRetiroEnTienda());
                ps.setNull(10, Types.INTEGER);
                ps.setNull(11, Types.BOOLEAN);
            } else if (envio instanceof Pesado pesado){
                ps.setInt(1, TIPO_PESADO);
                ps.setInt(2, pesado.getCostoBase());
                ps.setDouble(3, pesado.getPeso());
                ps.setDouble(4, pesado.getLargo());
                ps.setDouble(5, pesado.getAncho());
                ps.setString(6, pesado.getCodigo());
                ps.setString(7, pesado.getEstado());
                ps.setNull(8, Types.INTEGER);
                ps.setNull(9, Types.BOOLEAN);
                ps.setInt(10, pesado.getCostoPorKg());
                ps.setBoolean(11, pesado.isRequiereMaquina());
            }
            ps.executeUpdate();
            try(ResultSet keys = ps.getGeneratedKeys()){
                if (keys.next()){
                    envio.setId(keys.getInt(1));
                } else{
                    throw new SQLException("No fue posible obtener el identificador generado del envio");
                }
            }
        } catch (SQLException e){
            throw new PersistenciaException("No fue posible registar el envio en la base de datos.", e);
        }
    }

    @Override
    public void actualizar(Envio envio) throws PersistenciaException {
        String sql = """
                    UPDATE envio
                    SET id_tipo = ?, costo_base = ?, peso = ?, largo = ?, ancho = ?, codigo = ?, estado = ?,
                    nivel_prioridad = ?, retiro_en_tienda = ?, costo_por_kg = ?, requiere_maquina = ?
                    WHERE id = ?
                """;

        try (Connection conn = ConexionBD.getConnetcion();
            PreparedStatement ps = conn.prepareStatement(sql)){
            if (envio instanceof Liviano liviano){
                ps.setInt(1, TIPO_LIVIANO);
                ps.setInt(2, liviano.getCostoBase());
                ps.setDouble(3, liviano.getPeso());
                ps.setDouble(4, liviano.getLargo());
                ps.setDouble(5, liviano.getAncho());
                ps.setString(6, liviano.getCodigo());
                ps.setString(7, liviano.getEstado());
                ps.setInt(8, liviano.getNivelPrioridad());
                ps.setBoolean(9, liviano.isRetiroEnTienda());
                ps.setNull(10, Types.INTEGER);
                ps.setNull(11, Types.BOOLEAN);
            } else if (envio instanceof Pesado pesado){
                ps.setInt(1, TIPO_PESADO);
                ps.setInt(2, pesado.getCostoBase());
                ps.setDouble(3, pesado.getPeso());
                ps.setDouble(4, pesado.getLargo());
                ps.setDouble(5, pesado.getAncho());
                ps.setString(6, pesado.getCodigo());
                ps.setString(7, pesado.getEstado());
                ps.setNull(8, Types.INTEGER);
                ps.setNull(9, Types.BOOLEAN);
                ps.setInt(10, pesado.getCostoPorKg());
                ps.setBoolean(11, pesado.isRequiereMaquina());
            }
            ps.setInt(12, envio.getId());
            ps.executeUpdate();
        } catch (SQLException e){
            throw new PersistenciaException("No fue posible actualizar los datos del envio en la base de datos", e);
        }
    }

    @Override
    public void eliminar(int id) throws PersistenciaException {
        String sql = "DELETE FROM envio WHERE id = ?";
        try(Connection conn = ConexionBD.getConnetcion();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible eliminar el envio en la base de datos", e);
        }
    }
}