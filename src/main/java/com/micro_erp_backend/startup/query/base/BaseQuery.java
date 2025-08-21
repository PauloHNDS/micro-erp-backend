package com.micro_erp_backend.startup.query.base;

import com.micro_erp_backend.startup.model.base.BaseDTO;
import com.micro_erp_backend.startup.model.base.BaseEntity;
import jakarta.persistence.EntityManager;
import lombok.SneakyThrows;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import java.lang.reflect.Constructor;

public class BaseQuery
        <
                DTO extends BaseDTO,
                Entity extends BaseEntity<?>,
                Repository extends JpaRepository<Entity,Long>
        > {

    protected final Class<DTO> dtoClass;

    protected final EntityManager entityManager;

    protected final Repository repository;

    protected final Class<Entity> entityClass;

    public BaseQuery(Repository repository, EntityManager entityManager, Class<DTO> dtoClass, Class<Entity> entityClass) {
        this.repository = repository;
        this.entityManager = entityManager;
        this.dtoClass = dtoClass;
        this.entityClass = entityClass;
    }

    public Page<DTO> get()  {
        Page<Entity> e = repository.findAll(pageable(15));

        return e.map(this::toDto);


    }

    @SneakyThrows
    public Page<DTO> get(int size) {

        Page<Entity> e = repository.findAll(pageable(size));

        return e.map(this::toDto);
    }

    @SneakyThrows
    public Page<DTO> get(int size, int page) {

        Page<Entity> e = repository.findAll(pageable(size,page));

        return e.map(this::toDto);
    }

    public DTO get(String code) throws Exception {

        final String jpql = "SELECT e FROM " + entityClass.getSimpleName() + " e WHERE e.code = :code";

        Entity entity = entityManager.createQuery(jpql, entityClass)
                .setParameter("code", code)
                .getSingleResult();

        return toDto(entity);

    }

    public Entity getEntity(String code) {

        final String jpql = "SELECT e FROM " + entityClass.getSimpleName() + " e WHERE e.code = :code";

        return entityManager.createQuery(jpql, entityClass)
                .setParameter("code", code)
                .getSingleResult();
    }

    Pageable pageable(int size) {
        return PageRequest.ofSize(size);
    }

    Pageable pageable(int size, int page) {
        return PageRequest.of(page,size);
    }

    public DTO toDto(Entity e) {
        try {
            Constructor<DTO> constructor = dtoClass.getConstructor(e.getClass());

            return constructor.newInstance(e);
        } catch (Exception ex) {
            System.out.println(ex.getClass());
        }

        return null;

    }

}
