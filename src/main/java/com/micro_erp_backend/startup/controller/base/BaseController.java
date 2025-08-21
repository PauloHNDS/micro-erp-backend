package com.micro_erp_backend.startup.controller.base;

import com.micro_erp_backend.startup.model.base.BaseCommand;
import com.micro_erp_backend.startup.model.base.BaseDTO;
import com.micro_erp_backend.startup.model.base.BaseEntity;
import com.micro_erp_backend.startup.query.base.BaseQuery;
import com.micro_erp_backend.startup.service.base.BaseService;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public abstract class BaseController<
        DTO extends BaseDTO,
        Command extends BaseCommand,
        Entity extends BaseEntity<Command>,
        Repository extends JpaRepository<Entity,Long>,
        Query extends BaseQuery<DTO,Entity,Repository>,
        Service extends BaseService<DTO,Command,Entity,Repository,Query>
        > {

    protected Query query;

    protected Service service;

    public BaseController(Query query, Service service) {
        this.query = query;
        this.service = service;
    }

    @GetMapping
    ResponseEntity<Page<DTO>> get() {

        Page<DTO> page = query.get();

        return ResponseEntity.status(HttpStatus.OK).body(page);
    }

    @GetMapping("/{code}")
    ResponseEntity<DTO> getByCode(@PathVariable String code) throws Exception {

        DTO dto = query.get(code);

        return ResponseEntity.status(HttpStatus.OK).body(dto);
    }

    @PostMapping
    ResponseEntity<DTO> create(@RequestBody Command command) throws Exception {

        var dto = service.create(command);

        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

    @PutMapping
    ResponseEntity<DTO> Update(@RequestBody Command command) throws Exception {

        DTO dto = service.update(command);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(dto);

    }

    @DeleteMapping("/{code}")
    ResponseEntity<DTO> delete(@PathVariable String code) throws Exception {

        DTO dto = service.delete(code);

        return ResponseEntity.status(HttpStatus.OK).body(dto);


    }


}
