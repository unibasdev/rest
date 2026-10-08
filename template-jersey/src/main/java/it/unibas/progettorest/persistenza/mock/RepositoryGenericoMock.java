package it.unibas.progettorest.persistenza.mock;

import it.unibas.progettorest.persistenza.DAOException;

import java.lang.reflect.Field;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class RepositoryGenericoMock {

    private final Map<Class, Map<Long, Object>> beans = new ConcurrentHashMap<>();
    private final AtomicLong prossimoId = new AtomicLong(1);

    @SuppressWarnings("unchecked")
    public <T> T findById(long id, Class<T> classe) {
        return (T) beans.getOrDefault(classe, Map.of()).get(id);
    }

    @SuppressWarnings("unchecked")
    public <T> List<T> findAll(Class<T> classe) {
        return new ArrayList<>((Collection<? extends T>) beans.getOrDefault(classe, Map.of()).values());
    }

    public <T> void saveOrUpdate(T bean) {
        Field field = getCampoId(bean);
        try {
            Long id = (Long) field.get(bean);
            if (id == null || id == 0) {
                id = getProssimoId();
                field.set(bean, id);
            }
            beans.computeIfAbsent(bean.getClass(), c -> new ConcurrentHashMap<>()).put(id, bean);
        } catch (IllegalAccessException | ClassCastException | IllegalArgumentException ex) {
            throw erroreCampoId(bean, ex);
        }
    }

    public <T> void delete(T bean) {
        Field field = getCampoId(bean);
        try {
            Long id = (Long) field.get(bean);
            Map<Long, Object> mappaBeans = beans.get(bean.getClass());
            if (id != null && mappaBeans != null) {
                mappaBeans.remove(id);
            }
        } catch (IllegalAccessException | ClassCastException ex) {
            throw erroreCampoId(bean, ex);
        }
    }

    private Field getCampoId(Object bean) {
        try {
            Field field = bean.getClass().getDeclaredField("id");
            field.setAccessible(true);
            return field;
        } catch (NoSuchFieldException | SecurityException ex) {
            throw erroreCampoId(bean, ex);
        }
    }

    private DAOException erroreCampoId(Object bean, Exception causa) {
        return new DAOException("Impossibile accedere alla proprieta' Long id del bean " + bean.getClass().getName()
                + ". Assicurarsi che la proprieta' esista", causa);
    }

    private long getProssimoId() {
        return prossimoId.getAndIncrement();
    }

}