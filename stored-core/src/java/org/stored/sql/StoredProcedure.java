/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql;

import java.sql.CallableStatement;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

import org.stored.jaxb.StoredType;
import org.stored.sql.bind.Binding;
import org.stored.sql.bind.ParameterBinding;
import org.stored.sql.handler.DatabaseHandler;
import org.stored.sql.parameter.Parameter;
import org.stored.sql.parameter.Parameters;
import org.stored.util.ConfigUtils;

/* $Id: StoredProcedure.java 459 2009-04-01 14:26:48Z nagashiba $ */

/**
 * ストアドプロシージャを実行する為のクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 459 $ $Date: 2009-04-01 23:26:48 +0900 (Wed, 01 Apr 2009) $
 * @since 1.0.0
 */
class StoredProcedure implements Stored {
	
    /** データベースを識別する為のハンドラ */
    private DatabaseHandler _handler;
	
	/** ストアドを実行する為の定義情報 */
	private StoredType _type;

	/** ステートメント */
	private CallableStatement _statement;

    /**
     * {@inheritDoc}
     */
	@Override
	public void init(DatabaseHandler handler, StoredType type) throws SQLException {
		_handler = handler;
		_type = type;
		if (_statement == null) {
			String sql = createSql(_type.getName(), _type.getArgs());
			_statement = _handler.getConnection().prepareCall(sql);
		}
	}

    /**
     * {@inheritDoc}
     */
	@Override
	public void destroy() throws SQLException {
		try {
			if (_statement == null) return;
			_statement.close();
			_statement = null;
		}
		catch (SQLException e) {
			_statement = null;
			throw e;
		}
	}

    /**
     * {@inheritDoc}
     */
	@Override
	public void execute(Parameters params) throws SQLException {
		statementSetting(_statement, _type, _handler, params);
		_statement.execute();
	}

    /**
     * {@inheritDoc}
     */
	@Override
	@SuppressWarnings("unchecked")
	public Object[] getOutParameterValues() throws SQLException {
		List result = new LinkedList();
		int count = 0;
		if (isFunction()) {
			result.add(_statement.getObject(1));
			count++;
		}
		for (int i = count; i < _type.getArgs().size(); i++) {
			if (_type.getArgs().get(i).equals(Parameter.IN)) continue;
			result.add(_statement.getObject(i + 1));
		}
		return result.toArray();
	}

    /**
     * {@inheritDoc}
     */
	@Override
	public boolean isProcedure() {
		return PROCEDURE.equals(_type.getType());
	}

    /**
     * {@inheritDoc}
     */
	@Override
	public boolean isFunction() {
		return FUNCTION.equals(_type.getType());
	}

	/**
	 * ステートメントを設定します。
	 * @param statement ステートメント
	 * @param type ストアドを実行する為の定義情報
	 * @param handler データベースを識別する為のハンドラ
	 * @param params ストアド引数
	 * @throws SQLException SQL例外
	 */
	protected void statementSetting(CallableStatement statement,
			StoredType type, DatabaseHandler handler, Parameters params) throws SQLException {
		Binding binding = new ParameterBinding(statement, type, handler);
		if (ConfigUtils.isParameterEmpty(type.getArgs())) {
			binding.setBinding(handler.getParameterParser(type), null);
		}
		else {
			binding.setBinding(handler.getParameterParser(type), params);
		}
	}

	/**
	 * ストアドコール文字列を生成します。
	 * @param name 実行するストアド名
	 * @param args 実行するストアド引数
	 * @return ストアドコール文字列
	 */
	@SuppressWarnings("unchecked")
	protected String createSql(String name, List args) {
		StringBuffer sql = new StringBuffer("{call ");
		sql.append(name);
		sql.append("(");
		for (int i = 0; i < ConfigUtils.getParameterCount(args); i++) {
			if (i > 0) {
				sql.append(",");
			}
			sql.append("?");
		}
		sql.append(")}");
		return sql.toString();
	}
}
