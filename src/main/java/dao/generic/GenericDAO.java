package dao.generic;

import exception.*;
import jakarta.persistence.EntityManager;
import model.Cliente;
import model.persistence.Persistence;
import server.PostgresSQL;


import java.util.List;

public abstract class GenericDAO<T extends Persistence> implements IGenericDAO<T>{
    EntityManager em;

    private Class<T> classe;

    public GenericDAO(Class<T> classe) {
        this.classe = classe;
    }
    public abstract Cliente buscarPorEmail(String email);

    @Override
    public void salvar(T entity) throws SalvarException {
        em = new PostgresSQL().getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(entity);
            em.getTransaction().commit();
        } catch (Exception ex) {
            throw new SalvarException(ex.getMessage());
        } finally {
            em.close();
        }
    }

    @Override
    public void atualizar(T entity) throws AtualizarException {
        em = new PostgresSQL().getEntityManager();

        try {
            em.getTransaction().begin();

            T existente = em.find(classe, entity.getEntityId());

            if (existente == null) {
                throw new AtualizarException("Entidade não encontrada para atualização");
            }

            em.merge(entity);

            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new AtualizarException(e.getMessage());
        } finally {
            em.close();
        }
    }

    @Override
    public void excluir(Integer id) throws ExcluirException {
        em  = new PostgresSQL().getEntityManager();

        try {
            em.getTransaction().begin();
            T entidade = em.find(classe, id);
            if (entidade != null) {
                em.remove(entidade);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            throw new ExcluirException(e.getMessage());
        } finally {
            em.close();
        }
    }

    @Override
    public T buscarPorId(Integer id) throws BuscarPorIdException {
        em  = new PostgresSQL().getEntityManager();

        try {
            T entidade = em.find(classe, id);
            if (entidade != null) {
               return  entidade;
            } else {
                return null;
            }
        } catch (Exception e) {
            throw new BuscarPorIdException(e.getMessage());
        } finally {
            em.close();
        }
    }

    @Override
    public List<T> buscarTodos() throws BuscarTodosEsception {
        em  = new PostgresSQL().getEntityManager();

        try {
            return em.createQuery("FROM " + classe.getSimpleName(), classe).getResultList();
        } catch (Exception e) {
            throw new BuscarTodosEsception(e.getMessage());
        } finally {
            em.close();
        }

    }

    @Override
    public void clearDataBase() throws ClearDataBase {
        em  = new PostgresSQL().getEntityManager();
        String truncateQuery = "TRUNCATE TABLE tb_venda_item, tb_estoque, tb_venda, tb_produto, tb_cliente RESTART IDENTITY CASCADE";

        try {
            em.getTransaction().begin();
            em.createNativeQuery(truncateQuery).executeUpdate();
            em.getTransaction().commit();
        } catch (Exception e) {
            throw new ClearDataBase(e.getMessage());
        } finally {
            em.close();
        }
    }
}
