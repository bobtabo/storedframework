/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql.statement.oracle;

/* $Id: TimeStampTzBuilder.java 464 2009-04-01 14:38:08Z nagashiba $ */

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Date;
import java.sql.SQLException;
import java.sql.Time;
import java.sql.Timestamp;

import oracle.jdbc.driver.OracleCallableStatement;
import oracle.sql.DATE;
import oracle.sql.TIMESTAMPTZ;

import org.stored.sql.parameter.Parameter;
import org.stored.sql.statement.StatementBuilder;

/**
 * TIMESTAMPTZ型パラメータのステートメント設定を行うクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 464 $ $Date: 2009-04-01 23:38:08 +0900 (Wed, 01 Apr 2009) $
 * @since 1.0.0
 */
public class TimeStampTzBuilder implements StatementBuilder {

    /**
     * {@inheritDoc}
     */
	@Override
	public void build(Connection con, CallableStatement statement, 
			int index,	Parameter parameter) throws SQLException {
		TIMESTAMPTZ value = null;
		if (parameter.getValue() instanceof Date) {
			value = new TIMESTAMPTZ(con, (Date) parameter.getValue());
		}
		else if (parameter.getValue() instanceof Time) {
			value = new TIMESTAMPTZ(con, (Time) parameter.getValue());
		}
		else if (parameter.getValue() instanceof Timestamp) {
			value = new TIMESTAMPTZ(con, (Timestamp) parameter.getValue());
		}
		else if (parameter.getValue() instanceof DATE) {
			value = new TIMESTAMPTZ(con, (DATE) parameter.getValue());
		}
		else if (parameter.getValue() instanceof TIMESTAMPTZ) {
			value = (TIMESTAMPTZ) parameter.getValue();
		}
		((OracleCallableStatement) statement).setTIMESTAMPTZ(index, value);
	}
}
