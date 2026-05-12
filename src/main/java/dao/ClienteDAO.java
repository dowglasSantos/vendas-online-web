package dao;

import dao.generic.GenericDAO;
import jakarta.persistence.EntityManager;
import model.Cliente;
import server.PostgresSQL;

public class ClienteDAO extends GenericDAO<Cliente> {
    public ClienteDAO() {
        super(Cliente.class);
    }

    public Cliente buscarPorEmail(String email){
        EntityManager entityManager = new PostgresSQL().getEntityManager();

        try{
            entityManager.getTransaction().begin();
            Cliente result = entityManager.find(Cliente.class, email);
            entityManager.getTransaction().commit();
            entityManager.close();

            return result;
        } catch(Exception e){
           e.printStackTrace();

            return null;
        }
    }
}
