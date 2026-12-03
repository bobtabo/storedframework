/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.entity;

/* $Id: TestNvarchar2.java 407 2009-01-23 06:51:15Z nagashiba $ */

/**
 * その他データ型テーブルのエンティティクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 407 $ $Date: 2009-01-23 15:51:15 +0900 $
 */
public class TestNvarchar2 extends OthertableEntity {

    /** シリアルバージョンID */
	private static final long serialVersionUID = 1407126872012908571L;

	/** nullable persistent field */
    private Object hoge;

    /** default constructor */
    public TestNvarchar2() {
    }

    public Object getHoge() {
        return this.hoge;
    }

    public void setHoge(Object hogeNvarchar2) {
        this.hoge = hogeNvarchar2;
    }
}
