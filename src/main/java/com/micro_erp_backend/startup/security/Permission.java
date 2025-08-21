package com.micro_erp_backend.startup.security;

public enum Permission {

    ROLE_PRODUTO_CREATE(Modulo.PRODUTO,"RPC"),
    ROLE_PRODUTO_DELETE(Modulo.PRODUTO,"RPD"),
    ROLE_PRODUTO_UPDATE(Modulo.PRODUTO,"RPU"),
    ROLE_PRODUTO_VIEW(Modulo.PRODUTO,"RPV"),
    ROLE_PRODUTO_ENTRY(Modulo.PRODUTO,"RPE"),

    ROLE_CLIENTE_CREATE(Modulo.CLIENTE,"RCC"),
    ROLE_CLIENTE_DELETE(Modulo.CLIENTE,"RCD"),
    ROLE_CLIENTE_UPDATE(Modulo.CLIENTE,"RCU"),
    ROLE_CLIENTE_VIEW(Modulo.CLIENTE,"RCV"),

    ROLE_ORDEM_CREATE(Modulo.COMPRA,"ROC"),
    ROLE_ORDEM_DELETE(Modulo.COMPRA,"ROD"),
    ROLE_ORDEM_UPDATE(Modulo.COMPRA,"ROU"),
    ROLE_ORDEM_VIEW(Modulo.COMPRA,"ROV"),

    ROLE_USUARIO_CREATE(Modulo.USUARIO,"RUC"),
    ROLE_USUARIO_DELETE(Modulo.USUARIO,"RUD"),
    ROLE_USUARIO_UPDATE(Modulo.USUARIO,"RUU"),
    ROLE_USUARIO_VIEW(Modulo.USUARIO,"RUV");

    private final Modulo modulo;
    private final String code;

    Permission(Modulo modulo, String code) {
        this.modulo = modulo;
        this.code = code;
    }
}
