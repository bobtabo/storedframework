/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sample.web.bean;

/* $Id: SampleInputBean.java 395 2009-01-23 06:36:39Z nagashiba $ */

import org.stored.sample.entity.TestTable;

/**
 * 検索条件ビーンクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 395 $ $Date: 2009-01-23 15:36:39 +0900 $
 */
public class SampleInputBean extends TestTable {

	/** シリアルバージョンID */
	private static final long serialVersionUID = -6652807707634766324L;

	/** 検索方法 */
	private String process;

	
	/**
	 * 検索方法を取得します。
	 * @return 検索方法
	 */
	public final String getProcess() {
		return process;
	}

	/**
	 * 検索方法を設定します。
	 * @param process 検索方法
	 */
	public final void setProcess(String process) {
		this.process = process;
	}
}
