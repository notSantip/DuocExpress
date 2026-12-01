package org.example.duocexpress.dao;

import org.example.duocexpress.model.Envio;

import java.util.List;

public interface EnvioDAO {
    List<Envio> obtenerTodos() throws PersistenciaException;
    void insertar(Envio envio) throws PersistenciaException;
    void actualizar(Envio envio) throws PersistenciaException;
    void eliminar(int id) throws PersistenciaException;
}
