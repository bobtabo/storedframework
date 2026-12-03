/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.entity;

/* $Id: OthertableEntity.java 407 2009-01-23 06:51:15Z nagashiba $ */


/**
 * その他データ型テーブルのIDを実装したエンティティクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 407 $ $Date: 2009-01-23 15:51:15 +0900 $
 */
public abstract class OthertableEntity extends AuditableEntity implements Othertable {

    /** シリアルバージョンID */
	private static final long serialVersionUID = -5775446673315404810L;

	/** identifier field */
    private Integer id;

    /**
     * 
     * @return
     */
    public Integer getId() {
        return this.id;
    }

    /**
     * 
     * @param id
     */
    public void setId(Integer id) {
        this.id = id;
    }
}
