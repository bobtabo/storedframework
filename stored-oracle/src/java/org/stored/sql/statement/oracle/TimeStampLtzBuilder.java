/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql.statement.oracle;

/* $Id: TimeStampLtzBuilder.java 464 2009-04-01 14:38:08Z nagashiba $ */

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Date;
import java.sql.SQLException;
import java.sql.Time;
import java.sql.Timestamp;

import oracle.jdbc.driver.OracleCallableStatement;
import oracle.sql.DATE;
import oracle.sql.TIMESTAMPLTZ;

import org.stored.sql.parameter.Parameter;
import org.stored.sql.statement.StatementBuilder;

/**
 * TIMESTAMPLTZ型パラメータのステートメント設定を行うクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 464 $ $Date: 2009-04-01 23:38:08 +0900 (Wed, 01 Apr 2009) $
 * @since 1.0.0
 */
public class TimeStampLtzBuilder implements StatementBuilder {

    /**
     * {@inheritDoc}
     */
	@Override
	public void build(Connection con, CallableStatement statement, 
			int index,	Parameter parameter) throws SQLException {
		TIMESTAMPLTZ value = null;
		if (parameter.getValue() instanceof Date) {
			value = new TIMESTAMPLTZ(con, (Date) parameter.getValue());
		}
		else if (parameter.getValue() instanceof Time) {
			value = new TIMESTAMPLTZ(con, (Time) parameter.getValue());
		}
		else if (parameter.getValue() instanceof Timestamp) {
			value = new TIMESTAMPLTZ(con, (Timestamp) parameter.getValue());
		}
		else if (parameter.getValue() instanceof DATE) {
			value = new TIMESTAMPLTZ(con, (DATE) parameter.getValue());
		}
		else if (parameter.getValue() instanceof TIMESTAMPLTZ) {
			value = (TIMESTAMPLTZ) parameter.getValue();
		}
		((OracleCallableStatement) statement).setTIMESTAMPLTZ(index, value);
	}
}
