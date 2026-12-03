/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql;

import java.sql.SQLException;

import org.stored.jaxb.StoredType;
import org.stored.sql.handler.DatabaseHandler;
import org.stored.sql.parameter.Parameters;

/* $Id: Stored.java 258 2008-06-16 14:38:29Z nagashiba $ */

/**
 * ストアド実行処理を提供する為のインターフェースです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 258 $ $Date: 2008-06-16 23:38:29 +0900 (Mon, 16 Jun 2008) $
 * @since 1.0.0
 */
public interface Stored {

	/** 実行するストアドがプロシージャであることを意味します */
	public static final String PROCEDURE = "procedure";

	/** 実行するストアドがファンクションであることを意味します */
	public static final String FUNCTION = "function";
	
	/**
	 * ストアド処理を初期化します。
	 * @param handler データベースを識別するためのハンドラ
	 * @param type ストアドを実行する為の定義情報
	 * @throws SQLException SQL例外
	 */
	public void init(DatabaseHandler handler, StoredType type) throws SQLException;

	/**
	 * ストアド処理を終了します。
	 * @throws SQLException SQL例外
	 */
	public void destroy() throws SQLException;

	/**
	 * ストアドを実行します。
     * @param params ストアド引数情報
	 * @throws SQLException SQL例外
	 */
	public void execute(Parameters params) throws SQLException;
	
	/**
	 * OUT パラメータ値を取得します
	 * @return OUT パラメータ値
	 * @throws SQLException SQL例外
	 */
	public Object[] getOutParameterValues() throws SQLException;
	
	/**
	 * ストアドプロシージャであるか確認します。
	 * @return ストアドプロシージャの場合 true を返します。
	 */
	public boolean isProcedure();
	
	/**
	 * ストアドファンクションであるか確認します。
	 * @return ストアドファンクションの場合 true を返します。
	 */
	public boolean isFunction();
}
