package service;

import jakarta.persistence.*;

public class DatabaseService {

    private static DatabaseService instance;
    private final EntityManager entityManager;

    private DatabaseService() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("Messenger");
        entityManager=emf.createEntityManager();
        entityManager.setFlushMode(FlushModeType.AUTO);

    }

    public static DatabaseService getInstance() {
        if (instance == null) {
            instance = new DatabaseService();
        }
        return instance;
    }

    public EntityManager getEntityManager() {
        return entityManager;
    }
}
