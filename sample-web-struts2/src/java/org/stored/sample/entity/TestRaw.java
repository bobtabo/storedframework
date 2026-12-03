/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.entity;

/* $Id: TestRaw.java 407 2009-01-23 06:51:15Z nagashiba $ */

/**
 * その他データ型テーブルのエンティティクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 407 $ $Date: 2009-01-23 15:51:15 +0900 $
 */
public class TestRaw extends OthertableEntity {

    /** シリアルバージョンID */
	private static final long serialVersionUID = -3035680318173190618L;

	/** nullable persistent field */
    private byte[] hoge;

    /** default constructor */
    public TestRaw() {
    }

    public byte[] getHoge() {
        return this.hoge;
    }

    public void setHoge(byte[] hogeRaw) {
        this.hoge = hogeRaw;
    }
}
