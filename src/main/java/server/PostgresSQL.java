package server;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class PostgresSQL {
    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("postgres");

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }
}
