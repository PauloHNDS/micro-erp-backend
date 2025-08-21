package com.micro_erp_backend.startup.service.base;

import com.micro_erp_backend.startup.model.base.BaseCommand;
import com.micro_erp_backend.startup.model.base.BaseDTO;
import com.micro_erp_backend.startup.model.base.BaseEntity;
import com.micro_erp_backend.startup.query.base.BaseQuery;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import java.lang.reflect.Constructor;

@Service
@Transactional
public abstract class BaseService<
        DTO extends BaseDTO,
        Command extends BaseCommand,
        Entity extends BaseEntity<Command>,
        Repository extends JpaRepository<Entity,Long>,
        Query extends BaseQuery<DTO,Entity,Repository>
        > {

    protected final Repository repository;

    protected final Class<Entity> entityClass;

    protected final Query query;

    public BaseService(Query query,Repository repository,Class<Entity> entityClass) {
        this.query = query;
        this.repository = repository;
        this.entityClass = entityClass;
    }

    public DTO create(Command command) throws Exception {

        Entity entity = toEntity(command);

        entity = repository.save(entity);

        return query.toDto(entity);

    }
    public DTO update(Command command) throws Exception {

        if (command.getCode() == null) {
            throw new Exception("");
        }

        Entity entity = query.getEntity(command.getCode().toString());

        entity.update(command);

        entity = repository.save(entity);

        return query.toDto(entity);

    }

    public DTO delete(String code) throws Exception  {

        if (code.isEmpty()) {
            throw new Exception("");
        }

        Entity entity = query.getEntity(code);

        entity.delete();

        entity = repository.save(entity);

        return query.toDto(entity);

    }

    public Entity toEntity(Command e) throws Exception {

        Constructor<Entity> constructor = entityClass.getConstructor(e.getClass());

        return constructor.newInstance(e);
    }


}
