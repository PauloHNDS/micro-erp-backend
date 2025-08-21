create table produto(
	id BIGSERIAL NOT NULL,
	code UUID not null UNIQUE,
	nome varchar(100) not null,
	descricao varchar(255) not null,
	preco NUMERIC(10,4) NOT null,
	quantidade_estoque int not null,
	quantidade_minima int not null,
	quantidade_maxima int not null,
	criado_em TIMESTAMP WITHOUT TIME ZONE NOT null,
	atualizado_em TIMESTAMP WITHOUT TIME ZONE null,
	apagado_em TIMESTAMP WITHOUT TIME ZONE null,
	apagado bool default FALSE,
	PRIMARY KEY (id)
);
create table cliente(
	id bigserial not null,
	code uuid not null unique,
	nome varchar(100) not null,
	documento varchar(20) not null,
	clienteTipo varchar(20) not null,
	email varchar(100) not null,
	telefone varchar(12) not null,
	logradouro varchar(100) not null,
	numero varchar(20) not null,
	cidade varchar(100) not null,
	estado varchar(100) not null,
	bairro varchar(100) not null,
	criado_em TIMESTAMP WITHOUT TIME ZONE NOT null,
	atualizado_em TIMESTAMP WITHOUT TIME ZONE null,
	apagado_em TIMESTAMP WITHOUT TIME ZONE null,
	apagado bool default FALSE,
	PRIMARY KEY (id)
);
create table role(
	id BIGSERIAL NOT NULL,
	nome varchar(100) not null,
	PRIMARY KEY (id)
);
create table usuario(
	id BIGSERIAL NOT NULL,
	code UUID not null UNIQUE,
	nome varchar(100) not null,
	email varchar(100) not null,
    telefone varchar(20) not null,
    senha varchar(100) not null,
	criado_em TIMESTAMP WITHOUT TIME ZONE NOT null,
	atualizado_em TIMESTAMP WITHOUT TIME ZONE null,
	apagado_em TIMESTAMP WITHOUT TIME ZONE null,
	apagado bool default FALSE,
	PRIMARY KEY (id)
);
create TABLE usuario_role(
	usuario_id BIGINT NOT NULL,
    role_id BIGINT NOT NULL,
    PRIMARY KEY (usuario_id, role_id),
    FOREIGN KEY (usuario_id) REFERENCES usuario(id),
    FOREIGN KEY (role_id) REFERENCES role(id)
);
create table pedido(
	id bigserial not null,
	code UUID not null UNIQUE,
	data DATE not null default CURRENT_DATE,
	total NUMERIC(10,4) NOT null,
	cliente_id BIGINT not null,
	usuario_id BIGINT not null,
	criado_em TIMESTAMP WITHOUT TIME ZONE NOT null,
	atualizado_em TIMESTAMP WITHOUT TIME ZONE null,
	apagado_em TIMESTAMP WITHOUT TIME ZONE null,
	apagado bool default FALSE,
	PRIMARY KEY (id),
	FOREIGN KEY (cliente_id) REFERENCES cliente(id),
	FOREIGN KEY (usuario_id) REFERENCES usuario(id)
);
create table pedido_produto(
	id BIGSERIAL NOT null,
	code UUID not null UNIQUE,
	pedido_id BIGINT not null,
	produto_id BIGINT not null,
	quantidade int not null,
	total NUMERIC(10,4) NOT null,
	criado_em TIMESTAMP WITHOUT TIME ZONE NOT null,
	atualizado_em TIMESTAMP WITHOUT TIME ZONE null,
	apagado_em TIMESTAMP WITHOUT TIME ZONE null,
	apagado bool default FALSE,
	PRIMARY KEY (id),
	FOREIGN KEY (pedido_id) REFERENCES pedido(id),
	FOREIGN KEY (produto_id) REFERENCES produto(id)
);