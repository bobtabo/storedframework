/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql;

import java.sql.CallableStatement;
import java.sql.SQLException;
import java.util.List;

import org.stored.jaxb.StoredType;
import org.stored.sql.bind.Binding;
import org.stored.sql.bind.ParameterBinding;
import org.stored.sql.handler.DatabaseHandler;
import org.stored.sql.parameter.Parameters;
import org.stored.util.ConfigUtils;

/* $Id: StoredFunction.java 315 2008-08-12 03:19:07Z nagashiba $ */

/**
 * ストアドファンクションを実行する為のクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 315 $ $Date: 2008-08-12 12:19:07 +0900 (Tue, 12 Aug 2008) $
 * @since 1.0.0
 */
class StoredFunction extends StoredProcedure {

    /**
     * {@inheritDoc}
     */
	@Override
	protected void statementSetting(CallableStatement statement,
			StoredType type, DatabaseHandler handler, Parameters params) throws SQLException {
		Binding binding = new ParameterBinding(statement, type, handler);
		if (ConfigUtils.isParameterEmpty(type.getArgs())) {
			handler.setFunctionResult(statement, 1, params.get(0).getType());
		}
		else {
			binding.setBinding(handler.getParameterParser(type), params);
		}
	}
	
    /**
     * {@inheritDoc}
     */
	@Override
	@SuppressWarnings("unchecked")
	protected String createSql(String name, List args) {
		StringBuffer sql = new StringBuffer(super.createSql(name, args));
		sql.insert(1, "? = ");
		return sql.toString();
	}
}
