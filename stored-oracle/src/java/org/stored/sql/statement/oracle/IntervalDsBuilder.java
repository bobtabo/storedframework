/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql.statement.oracle;

/* $Id: IntervalDsBuilder.java 464 2009-04-01 14:38:08Z nagashiba $ */

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.text.MessageFormat;

import oracle.jdbc.driver.OracleCallableStatement;
import oracle.sql.INTERVALDS;

import org.stored.sql.parameter.Parameter;
import org.stored.sql.statement.StatementBuilder;

/**
 * INTERVALDS型パラメータのステートメント設定を行うクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 464 $ $Date: 2009-04-01 23:38:08 +0900 (Wed, 01 Apr 2009) $
 * @since 1.0.0
 */
public class IntervalDsBuilder implements StatementBuilder {
	
	/** 日時分秒の期間であることを意味します */
	private static final String INTERVAL_DAY_TO_SECOND = "INTERVAL {0} DAY TO SECOND";

    /**
     * {@inheritDoc}
     */
	@Override
	public void build(Connection con, CallableStatement statement, 
			int index,	Parameter parameter) throws SQLException {
		INTERVALDS value = new INTERVALDS(MessageFormat.format(
				(String) parameter.getValue(), new Object[] { INTERVAL_DAY_TO_SECOND }));
		((OracleCallableStatement) statement).setINTERVALDS(index, value);
	}
}
