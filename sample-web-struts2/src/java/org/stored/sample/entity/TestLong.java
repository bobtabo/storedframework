/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.entity;

/* $Id: TestLong.java 407 2009-01-23 06:51:15Z nagashiba $ */

/**
 * その他データ型テーブルのエンティティクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 407 $ $Date: 2009-01-23 15:51:15 +0900 $
 */
public class TestLong extends OthertableEntity {

    /** シリアルバージョンID */
	private static final long serialVersionUID = -4087973712968785565L;

	/** nullable persistent field */
    private String hoge;

    /** default constructor */
    public TestLong() {
    }

    public String getHoge() {
        return this.hoge;
    }

	public void setHoge(String hoge) {
		this.hoge = hoge;
	}
}
