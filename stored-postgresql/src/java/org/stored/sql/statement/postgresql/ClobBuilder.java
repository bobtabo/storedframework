/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql.statement.postgresql;

/* $Id: ClobBuilder.java 465 2009-04-01 14:43:20Z nagashiba $ */

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

import org.stored.sql.parameter.Parameter;
import org.stored.sql.statement.StatementBuilder;

/**
 * CLOB型パラメータのステートメント設定を行うクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 465 $ $Date: 2009-04-01 23:43:20 +0900 (Wed, 01 Apr 2009) $
 * @since 1.0.0.0
 */
public class ClobBuilder implements StatementBuilder {
	
    /**
     * {@inheritDoc}
     */
	@Override
	public void build(Connection con, CallableStatement statement, 
			int index,	Parameter parameter) throws SQLException {
		String value = (String) parameter.getValue();
		statement.setString(index, value);
	}
}
