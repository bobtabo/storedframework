/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql.bind;

/* $Id: ParameterBinding.java 462 2009-04-01 14:33:56Z nagashiba $ */

import java.sql.CallableStatement;
import java.sql.SQLException;

import org.stored.jaxb.StoredType;
import org.stored.sql.Stored;
import org.stored.sql.handler.DatabaseHandler;
import org.stored.sql.parameter.Parameter;
import org.stored.sql.parameter.Parameters;

/**
 * ステートメントに引数をバインドするクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 462 $ $Date: 2009-04-01 23:33:56 +0900 (Wed, 01 Apr 2009) $
 * @since 1.0.0
 */
public class ParameterBinding extends BaseParameterBinding {

	/** ストアドプロシージャを実行するステートメント */
	private CallableStatement _statement;
	
	/** ストアドを実行する為の定義情報 */
	private StoredType _type;
	
    /** データベースを識別するためのハンドラ */
    private DatabaseHandler _handler;

	/**
	 * コンストラクタ
	 * @param statement ストアドプロシージャを実行するステートメント
	 * @param type ストアドを実行する為の定義情報
	 * @param handler データベースを識別するためのハンドラ
	 */
	public ParameterBinding(CallableStatement statement, StoredType type, DatabaseHandler handler) {
		_statement = statement;
		_type = type;
		_handler = handler;
	}

    /**
     * {@inheritDoc}
     */
	@Override
	public Object getBindObject() {
		return _statement;
	}
	
    /**
     * {@inheritDoc}
     */
	@Override
	protected void setBindingProcess(Parameters params) throws BindingException {
		int index = 1;
		try {
			Parameters _params = new Parameters();
			_params.addAll(params);
			if (_type.getType().equals(Stored.FUNCTION)) {
				_handler.setFunctionResult(_statement, index, _params.get(index - 1).getType());
				_params.remove(index - 1);
				index++;
			}
			setStatement(index, _params);
		}
		catch (SQLException e) {
			throw new BindingException("ストアドID：" + _type.getId(), e);
		}
	}
	
    /**
     * ステートメントへパラメータを設定します。
     * @param index インデックス 
     * @param param ストアド引数情報
     * @throws SQLException SQL例外
     */
	protected void setStatement(int index, Parameters param) throws SQLException {
        for (int i = 0; i < param.size(); i++) {
        	Parameter parameter = param.get(i);
        	int parameterIndex = i + index;
        	if (parameter.isOut()) {
        		_handler.registerOutParameter(_statement, parameterIndex, parameter.getType());
        	}
        	else if (parameter.isInOut()) {
        		_handler.setParameter(_statement, parameterIndex, parameter);
        		_handler.registerOutParameter(_statement, parameterIndex, parameter.getType());
        	}
        	else {
        		_handler.setParameter(_statement, parameterIndex, parameter);
        	}
        }
    }
}
