package com.sist.web.vo;

import lombok.Data;

/*
 * 	ID	NUMBER
	USERNAME	VARCHAR2(50 BYTE)
	PASSWORD	VARCHAR2(300 BYTE)
	ENABLED	NUMBER(1,0)
 */
@Data
public class UsersVO {
	private int id, enabled;
	private String username, password;
}
