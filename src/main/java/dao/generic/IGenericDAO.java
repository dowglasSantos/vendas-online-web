package dao.generic;


import exception.*;
import model.persistence.Persistence;

import java.util.List;

public interface IGenericDAO<T extends Persistence> {
    void salvar(T entity) throws SalvarException;
    void atualizar(T entity) throws AtualizarException;
    void excluir(Integer id) throws ExcluirException;
    T buscarPorId(Integer id) throws BuscarPorIdException;
    List<T> buscarTodos() throws BuscarTodosEsception;
    void clearDataBase() throws ClearDataBase;
}
