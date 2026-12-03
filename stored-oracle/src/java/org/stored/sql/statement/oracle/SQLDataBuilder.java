/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql.statement.oracle;

/* $Id: SQLDataBuilder.java 464 2009-04-01 14:38:08Z nagashiba $ */

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLData;
import java.sql.SQLException;
import java.sql.Types;
import java.util.HashMap;
import java.util.Map;

import org.stored.sql.parameter.Parameter;
import org.stored.sql.statement.StatementBuilder;

/**
 * SQLData型パラメータのステートメント設定を行うクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 464 $ $Date: 2009-04-01 23:38:08 +0900 (Wed, 01 Apr 2009) $
 * @since 1.0.0.1
 */
public class SQLDataBuilder implements StatementBuilder {

    /**
     * {@inheritDoc}
     */
	@Override
	public void build(Connection con, CallableStatement statement, 
			int index,	Parameter parameter) throws SQLException {
		try {
			Map<String, Class<?>> map = con.getTypeMap();
			if (map == null) map = new HashMap<String, Class<?>>();
			SQLData data = (SQLData) parameter.getValue();
			String name = parameter.getValue().getClass().getName();
			map.put(data.getSQLTypeName(), Class.forName(name));
			statement.setObject(index, parameter.getValue(), Types.STRUCT);
		}
		catch (StringIndexOutOfBoundsException e) {
			e.printStackTrace();
			throw new SQLException(e.getMessage());
		}
		catch (ClassNotFoundException e) {
			throw new SQLException(e.getMessage());
		}
	}
}
