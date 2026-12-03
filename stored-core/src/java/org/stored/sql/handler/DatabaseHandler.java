/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql.handler;

/* $Id: DatabaseHandler.java 258 2008-06-16 14:38:29Z nagashiba $ */

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

import org.stored.jaxb.StoredType;
import org.stored.sql.bind.parser.Parser;
import org.stored.sql.parameter.Parameter;

/**
 * データベース固有のステートメント設定を提供するインターフェースです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 258 $ $Date: 2008-06-16 23:38:29 +0900 (Mon, 16 Jun 2008) $
 * @since 1.0.0
 */
public interface DatabaseHandler {

	/** データベースハンドラを識別するキー名 */
	public static final String ID = DatabaseHandler.class.getName();

	/**
	 * コネクションを取得します。
	 * @return コネクション
	 */
	public Connection getConnection();

	/**
	 * コネクションを設定します。
	 * @param connection コネクション
	 */
	public void setConnection(Connection connection);
	
	/**
	 * ファンクション戻り値をステートメントに設定します。
	 * @param statement ステートメント
	 * @param index パラメータのインデックス
	 * @param type java.sql.Types によって定義される SQL の型コード
	 * @throws SQLException データベースアクセスエラーが発生した場合
	 */
	public void setFunctionResult(CallableStatement statement, int index, int type) throws SQLException;

	/**
	 * 順番 index の OUT パラメータを JDBC の型の type に登録します。
	 * @param statement ステートメント
	 * @param index パラメータのインデックス
	 * @param type java.sql.Types によって定義される SQL の型コード
	 * @throws SQLException データベースアクセスエラーが発生した場合
	 */
	public void registerOutParameter(CallableStatement statement, int index, int type) throws SQLException;
	
    /**
     * ステートメントへパラメータを設定します。
	 * @param statement ステートメント
     * @param index インデックス 
     * @param parameter ストアド引数情報
     * @throws SQLException SQL例外
     */
	public void setParameter(CallableStatement statement, int index, Parameter parameter) throws SQLException;
	
	/**
	 * パラメータ解析を行うオブジェクトを取得します。
	 * @param type ストアドを実行する為の定義情報
	 * @return パラメータ解析を行うオブジェクト
	 */
	public Parser getParameterParser(StoredType type);
	
	/**
	 * 結果セット解析を行うオブジェクトを取得します。
	 * @return 結果セット解析を行うオブジェクト
	 */
	public Parser getResultSetParser();
}
