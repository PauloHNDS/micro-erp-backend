package com.micro_erp_backend.startup.model.base;

public interface IBaseEntityOperation<Command extends BaseCommand> {

    void update(Command command);

    void delete();

}
