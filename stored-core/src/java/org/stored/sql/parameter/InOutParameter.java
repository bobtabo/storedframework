/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql.parameter;

/* $Id: InOutParameter.java 258 2008-06-16 14:38:29Z nagashiba $ */

/**
 * ストアド引数情報を格納するクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 258 $ $Date: 2008-06-16 23:38:29 +0900 (Mon, 16 Jun 2008) $
 * @since 1.0.0
 */
class InOutParameter extends BaseParameter {

	/**
	 * コンストラクタ
	 * @param name ストアド引数名
	 * @param value ストアド引数
	 * @param type java.sql.Types によって定義される SQL の型コード
	 */
	public InOutParameter(String name, Object value, int type) {
		super(name, value, type);
	}
	
    /**
     * {@inheritDoc}
     */
	@Override
	public boolean isInOut() {
		return true;
	}
}
