/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql.handler;

/* $Id: MappingHandler.java 258 2008-06-16 14:38:29Z nagashiba $ */

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.stored.jaxb.StoredMapping;

/**
 * データベースの結果セットをオブジェクトへ格納する為のインターフェースです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 258 $ $Date: 2008-06-16 23:38:29 +0900 (Mon, 16 Jun 2008) $
 * @since 1.0.0
 */
public interface MappingHandler {

	/**
	 * データベースの結果セットをマッピングします
	 * @param mapping マッピング設定
	 * @param rs データベースの結果セット
	 * @param con コネクション
	 * @return データベースの結果セットをマッピングしたオブジェクト
	 * @throws SQLException SQL例外
	 */
	public Object mapping(StoredMapping mapping, ResultSet rs, Connection con) throws SQLException;
}
