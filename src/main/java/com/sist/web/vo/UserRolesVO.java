package com.sist.web.vo;

import lombok.Data;

/*
 * 	ID	NUMBER
	USER_ID	NUMBER
	ROLE_NAME	VARCHAR2(50 BYTE)
 */
@Data
public class UserRolesVO {
	private int id, user_id;
	private String role_name;
}
