/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.entity;

/* $Id: TestNchar.java 407 2009-01-23 06:51:15Z nagashiba $ */

/**
 * その他データ型テーブルのエンティティクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 407 $ $Date: 2009-01-23 15:51:15 +0900 $
 */
public class TestNchar extends OthertableEntity {

    /** シリアルバージョンID */
	private static final long serialVersionUID = 3706557510688548162L;

	/** nullable persistent field */
    private Object hoge;

    /** default constructor */
    public TestNchar() {
    }

    public Object getHoge() {
        return this.hoge;
    }

    public void setHoge(Object hogeNchar) {
        this.hoge = hogeNchar;
    }
}
