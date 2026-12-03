/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql.parameter;

/* $Id: BaseParameter.java 462 2009-04-01 14:33:56Z nagashiba $ */

/**
 * ストアド引数情報を格納する為の基本クラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 462 $ $Date: 2009-04-01 23:33:56 +0900 (Wed, 01 Apr 2009) $
 * @since 1.0.0
 */
abstract class BaseParameter implements Parameter {

	/** ストアド引数名 */
	private String name;
	
	/** ストアド引数 */
	private Object value;
	
	/** java.sql.Types によって定義される SQL の型コード */
	private int type;
	
	/**
	 * コンストラクタ
	 * @param name ストアド引数名
	 * @param value ストアド引数
	 * @param type java.sql.Types によって定義される SQL の型コード
	 */
	public BaseParameter(String name, Object value, int type) {
		this.name = name;
		this.value = value;
		this.type = type;
	}

    /**
     * {@inheritDoc}
     */
	@Override
	public String getName() {
		return name;
	}

    /**
     * {@inheritDoc}
     */
	@Override
	public void setName(String name) {
		this.name = name;
	}

    /**
     * {@inheritDoc}
     */
	@Override
	public Object getValue() {
		return value;
	}

    /**
     * {@inheritDoc}
     */
	@Override
	public void setValue(Object value) {
		this.value = value;
	}

    /**
     * {@inheritDoc}
     */
	@Override
	public int getType() {
		return type;
	}

    /**
     * {@inheritDoc}
     */
	@Override
	public void setType(int type) {
		this.type = type;
	}

    /**
     * {@inheritDoc}
     */
	@Override
	public boolean isIn() {
		return false;
	}

    /**
     * {@inheritDoc}
     */
	@Override
	public boolean isOut() {
		return false;
	}

    /**
     * {@inheritDoc}
     */
	@Override
	public boolean isInOut() {
		return false;
	}
}
