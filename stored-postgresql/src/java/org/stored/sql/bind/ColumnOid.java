/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql.bind;

/* $Id: ColumnOid.java 293 2008-06-16 16:11:50Z nagashiba $ */

/**
 * 参照レコードのカラム情報を格納する為のクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 293 $ $Date: 2008-06-17 01:11:50 +0900 (Tue, 17 Jun 2008) $
 * @since 1.0.0.0
 */
public class ColumnOid {
	
	/** カラム名 */
	private String column;
	
	/** カラムOID */
	private int oid;
	
	/** カラム名とマッピングされたプロパティ名 */
	private String property;
	

	/**
	 * カラム名を取得します。
	 * @return カラム名
	 */
	public String getColumn() {
		return column;
	}

	/**
	 * カラム名を設定します。
	 * @param column カラム名
	 */
	public void setColumn(String column) {
		this.column = column;
	}

	/**
	 * カラムOIDを取得します。
	 * @return カラムOID
	 */
	public int getOid() {
		return oid;
	}

	/**
	 * カラムOIDを設定します。
	 * @param oid カラムOID
	 */
	public void setOid(int oid) {
		this.oid = oid;
	}

	/**
	 * カラム名とマッピングされたプロパティ名を取得します。
	 * @return カラム名とマッピングされたプロパティ名
	 */
	public String getProperty() {
		return property;
	}

	/**
	 * カラム名とマッピングされたプロパティ名を設定します。
	 * @param property カラム名とマッピングされたプロパティ名
	 */
	public void setProperty(String property) {
		this.property = property;
	}
}
