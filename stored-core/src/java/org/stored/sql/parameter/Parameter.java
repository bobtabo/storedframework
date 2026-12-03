/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql.parameter;

/* $Id: Parameter.java 258 2008-06-16 14:38:29Z nagashiba $ */

/**
 * ストアド引数情報を格納するクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 258 $ $Date: 2008-06-16 23:38:29 +0900 (Mon, 16 Jun 2008) $
 * @since 1.0.0
 */
public interface Parameter {
	
	/** 実行するストアドの引数がINパラメータであることを意味します */
	public static final String IN = "in";
	
	/** 実行するストアドの引数がOUTパラメータであることを意味します */
	public static final String OUT = "out";

	/** 実行するストアドの引数がIN/OUTパラメータであることを意味します */
	public static final String INOUT = "inout";

	/**
	 * ストアド引数名を取得します。
	 * @return ストアド引数名
	 */
	public String getName();

	/**
	 * ストアド引数名を設定します。
	 * @param name ストアド引数名
	 */
	public void setName(String name);

	/**
	 * ストアド引数を取得します。
	 * @return ストアド引数
	 */
	public Object getValue();

	/**
	 * ストアド引数を設定します。
	 * @param value ストアド引数
	 */
	public void setValue(Object value);

	/**
	 * java.sql.Types によって定義される SQL の型コードを取得します。
	 * @return java.sql.Types によって定義される SQL の型コード
	 */
	public int getType();

	/**
	 * java.sql.Types によって定義される SQL の型コードを設定します。
	 * @param type java.sql.Types によって定義される SQL の型コード
	 */
	public void setType(int type);
	
	/**
	 * INパラメータであることを確認します。
	 * @return INパラメータの場合 true を返します。
	 */
	public boolean isIn();
	
	/**
	 * OUTパラメータであることを確認します。
	 * @return OUTパラメータの場合 true を返します。
	 */
	public boolean isOut();
	
	/**
	 * INOUTパラメータであることを確認します。
	 * @return INOUTパラメータの場合 true を返します。
	 */
	public boolean isInOut();
}
