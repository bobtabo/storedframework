/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql.statement.postgresql;

/* $Id: PGobjectBuilder.java 465 2009-04-01 14:43:20Z nagashiba $ */

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.util.Map;

import org.postgresql.PGConnection;
import org.postgresql.util.PGobject;
import org.stored.sql.parameter.Parameter;
import org.stored.sql.statement.StatementBuilder;

/**
 * PGobject型パラメータのステートメント設定を行うクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 465 $ $Date: 2009-04-01 23:43:20 +0900 (Wed, 01 Apr 2009) $
 * @since 1.0.0.1
 */
public class PGobjectBuilder implements StatementBuilder {
	
    /**
     * {@inheritDoc}
     */
	@Override
	@SuppressWarnings({"deprecation"})
	public void build(Connection con, CallableStatement statement, 
			int index,	Parameter parameter) throws SQLException {
		try {
			PGConnection pgcon = (PGConnection) con;
			PGobject data = (PGobject) parameter.getValue();
			String type = data.getType();
			String name = parameter.getValue().getClass().getName();
			Map<String, Class<?>> map = con.getTypeMap();
			if ((map == null) || (map.get(type) == null)) {
				pgcon.addDataType(type, name);
			}
			statement.setObject(index, parameter.getValue(), Types.OTHER);
		}
		catch (StringIndexOutOfBoundsException e) {
			e.printStackTrace();
			throw new SQLException(e.getMessage());
		}
	}
}
