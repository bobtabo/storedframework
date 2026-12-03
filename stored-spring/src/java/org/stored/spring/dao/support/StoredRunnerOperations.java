/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.spring.dao.support;

/* $Id: StoredRunnerOperations.java 318 2008-08-12 03:19:50Z nagashiba $ */

import java.sql.SQLException;
import java.util.List;

import org.stored.sql.parameter.Parameters;

/**
 * ストアド実行方法を提供するインターフェースです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 318 $ $Date: 2008-08-12 12:19:50 +0900 (Tue, 12 Aug 2008) $
 * @since 1.0.0 (Oct,26,2005)
 */
public interface StoredRunnerOperations {

	/**
	 * ストアドを実行し、実行結果オブジェクトを取得します。
	 * @param id ストアドID
	 * @param parameters ストアド引数情報オブジェクト
	 * @return ストアド事項結果オブジェクト
	 * @throws SQLException SQL例外
	 */
	public Object queryForObject(String id, Parameters parameters) throws SQLException;

	/**
	 * ストアドを実行し、実行結果リストを取得します。
	 * @param id ストアドID
	 * @param parameters ストアド引数情報オブジェクト
	 * @return ストアド実行結果リスト
	 * @throws SQLException SQL例外
	 */
	@SuppressWarnings("unchecked")
	public List queryForList(String id, Parameters parameters) throws SQLException;

	/**
	 * ストアドを実行します。
	 * @param id ストアドID
	 * @param parameters ストアド引数情報オブジェクト
	 * @throws SQLException SQL例外
	 */
	public void execute(String id, Parameters parameters) throws SQLException;
}
