/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql.statement;

/* $Id: StatementBuilder.java 258 2008-06-16 14:38:29Z nagashiba $ */

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

import org.stored.sql.parameter.Parameter;

/**
 * 各データ型に対するステートメント設定を提供するインターフェースです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 258 $ $Date: 2008-06-16 23:38:29 +0900 (Mon, 16 Jun 2008) $
 * @since 1.0.0 (Oct,26,2006)
 */
public interface StatementBuilder {
	
	/**
	 * ステートメントにパラメータを設定します。
	 * @param con コネクション
	 * @param statement ステートメント
     * @param index インデックス 
     * @param parameter ストアド引数情報
	 * @throws SQLException SQL例外
	 */
	public void build(Connection con, CallableStatement statement, 
			int index,	Parameter parameter) throws SQLException;
}
