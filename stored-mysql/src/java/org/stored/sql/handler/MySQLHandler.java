/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql.handler;

/* $Id: MySQLHandler.java 463 2009-04-01 14:34:28Z nagashiba $ */

import java.sql.CallableStatement;
import java.sql.SQLException;

import org.stored.sql.statement.StatementBuilder;

/**
 * MySQL固有のステートメント設定を行うクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 463 $ $Date: 2009-04-01 23:34:28 +0900 (Wed, 01 Apr 2009) $
 * @since 1.0.0
 */
public class MySQLHandler extends BaseDatabaseHandler {

    /**
     * {@inheritDoc}
     */
	@Override
	public void setFunctionResult(CallableStatement statement, int index, int type) throws SQLException {
		statement.registerOutParameter(index, type);
	}

    /**
     * {@inheritDoc}
     */
	@Override
	public void registerOutParameter(CallableStatement statement, int index, int type) throws SQLException {
		statement.registerOutParameter(index, type);
	}

    /**
     * {@inheritDoc}
     */
	@Override
	protected StatementBuilder getBuilder(CallableStatement statement, int sqlType) {
		return null;
	}
}
