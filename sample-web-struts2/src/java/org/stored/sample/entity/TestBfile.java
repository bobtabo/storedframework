/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.entity;

/* $Id: TestBfile.java 407 2009-01-23 06:51:15Z nagashiba $ */

/**
 * その他データ型テーブルのエンティティクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 407 $ $Date: 2009-01-23 15:51:15 +0900 $
 */
public class TestBfile extends OthertableEntity {

    /** シリアルバージョンID */
	private static final long serialVersionUID = -7375086870916445714L;

	/** nullable persistent field */
    private Object hoge;

    /** default constructor */
    public TestBfile() {
    }

    public Object getHoge() {
        return this.hoge;
    }

    public void setHoge(Object hogeBfile) {
        this.hoge = hogeBfile;
    }
}
