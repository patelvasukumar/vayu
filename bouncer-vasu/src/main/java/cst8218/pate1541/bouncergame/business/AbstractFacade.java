package cst8218.pate1541.bouncergame.business;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;

public abstract class AbstractFacade<T> {

    private Class<T> entityClass;

    public AbstractFacade(Class<T> entityClass) {
        this.entityClass = entityClass;
    }

    protected abstract EntityManager getEntityManager();

    public void create(T entity) {
        getEntityManager().persist(entity);
    }

    public void edit(T entity) {
        getEntityManager().merge(entity);
    }

    public void remove(T entity) {
        getEntityManager().remove(getEntityManager().merge(entity));
    }

    public T find(Object id) {
        return getEntityManager().find(entityClass, id);
    }

    public List<T> findAll() {

        TypedQuery<T> query = getEntityManager().createQuery("SELECT e FROM " + entityClass.getSimpleName() + " e",entityClass);

        return query.getResultList();

    }

    public List<T> findRange(int[] range) {

        TypedQuery<T> query = getEntityManager().createQuery("SELECT e FROM " + entityClass.getSimpleName() + " e",entityClass);

        query.setFirstResult(range[0]);
        query.setMaxResults(range[1] - range[0] + 1);

        return query.getResultList();

    }

    public int count() {

        TypedQuery<Long> query = getEntityManager().createQuery(
                "SELECT COUNT(e) FROM "
                + entityClass.getSimpleName() + " e",
                Long.class);

        return query.getSingleResult().intValue();

    }

}
