package com.sist.web.vo;

import lombok.Data;

/*
 * 	ID	NUMBER
	ROLE_NAME	VARCHAR2(50 BYTE)
	PERM_NAME	VARCHAR2(50 BYTE)
 */
@Data
public class RolePermVO {
	private int id;
	private String role_name, perm_name;
}
