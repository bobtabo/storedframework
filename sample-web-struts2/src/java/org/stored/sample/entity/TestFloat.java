/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.entity;

/* $Id: TestFloat.java 407 2009-01-23 06:51:15Z nagashiba $ */

/**
 * その他データ型テーブルのエンティティクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 407 $ $Date: 2009-01-23 15:51:15 +0900 $
 */
public class TestFloat extends OthertableEntity {

    /** シリアルバージョンID */
	private static final long serialVersionUID = -7876718400642091134L;

	/** nullable persistent field */
    private Float hoge;

    /** default constructor */
    public TestFloat() {
    }

    public Float getHoge() {
        return this.hoge;
    }

    public void setHoge(Float hogeFloat) {
        this.hoge = hogeFloat;
    }
}
