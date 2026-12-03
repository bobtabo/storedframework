/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.entity;

/* $Id: Othertable.java 407 2009-01-23 06:51:15Z nagashiba $ */

/**
 * その他データ型テーブルのインターフェースです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 407 $ $Date: 2009-01-23 15:51:15 +0900 $
 */
public interface Othertable extends Auditable {

	/**
	 * 
	 * @return
	 */
	public Integer getId();

	/**
	 * 
	 * @param id
	 */
    public void setId(Integer id);
}
