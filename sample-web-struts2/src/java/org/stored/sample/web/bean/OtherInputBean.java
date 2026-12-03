/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.web.bean;

import java.io.Serializable;

public class OtherInputBean implements Serializable {

	/** シリアルバージョンID */
	private static final long serialVersionUID = 7031476216075760280L;

	private String hoge;

	public String getHoge() {
		return hoge;
	}

	public void setHoge(String hoge) {
		this.hoge = hoge;
	}
}
