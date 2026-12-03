/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql.handler;

/* $Id: BaseDatabaseHandler.java 462 2009-04-01 14:33:56Z nagashiba $ */

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

import org.stored.jaxb.StoredType;
import org.stored.sql.bind.parser.ParameterParser;
import org.stored.sql.bind.parser.Parser;
import org.stored.sql.bind.parser.ResultSetParser;
import org.stored.sql.parameter.Parameter;
import org.stored.sql.statement.StatementBuilder;

/**
 * データベース固有のステートメント設定を行う為の基本クラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 462 $ $Date: 2009-04-01 23:33:56 +0900 (Wed, 01 Apr 2009) $
 * @since 1.0.0
 */
public abstract class BaseDatabaseHandler implements DatabaseHandler {

	/** コネクション */
	private Connection connection;

    /**
     * {@inheritDoc}
     */
	@Override
	public Connection getConnection() {
		return connection;
	}

    /**
     * {@inheritDoc}
     */
	@Override
	public void setConnection(Connection connection) {
		this.connection = connection;
	}

    /**
     * {@inheritDoc}
     */
	@Override
	public void setParameter(CallableStatement statement, int index, Parameter parameter) throws SQLException {
		if (parameter.getValue() == null) {
			statement.setNull(index, parameter.getType());
			return;
		}
		
		StatementBuilder builder = getBuilder(statement, parameter.getType());
		
		if (builder != null) {
			builder.build(getConnection(), statement, index, parameter);
		}
		else {
			statement.setObject(index, parameter.getValue());
		}
	}

    /**
     * {@inheritDoc}
     */
	@Override
	public Parser getParameterParser(StoredType type) {
		return new ParameterParser(type);
	}

    /**
     * {@inheritDoc}
     */
	@Override
	public Parser getResultSetParser() {
		return new ResultSetParser();
	}
	
	/**
	 * 各データ型のステートメント設定オブジェクトを取得します。
	 * @param statement ステートメント
	 * @param sqlType SQL の型コード
	 * @return 各データ型のステートメント設定オブジェクト
	 */
	protected abstract StatementBuilder getBuilder(CallableStatement statement, int sqlType);
}
