package com.micro_erp_backend.startup.model.role;

import com.micro_erp_backend.startup.security.Permission;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class RoleCommand {

    private Permission nome;

}
