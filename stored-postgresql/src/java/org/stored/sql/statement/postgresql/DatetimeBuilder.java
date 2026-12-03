/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql.statement.postgresql;

/* $Id: DatetimeBuilder.java 465 2009-04-01 14:43:20Z nagashiba $ */

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Date;
import java.sql.SQLException;
import java.sql.Time;
import java.sql.Timestamp;
import java.sql.Types;
import java.util.Calendar;

import org.stored.sql.parameter.Parameter;
import org.stored.sql.statement.StatementBuilder;

/**
 * 日付型パラメータのステートメント設定を行うクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 465 $ $Date: 2009-04-01 23:43:20 +0900 (Wed, 01 Apr 2009) $
 * @since 1.0.0.0
 */
public class DatetimeBuilder implements StatementBuilder {
	
    /**
     * {@inheritDoc}
     */
	@Override
	public void build(Connection con, CallableStatement statement, 
			int index,	Parameter parameter) throws SQLException {
		Object object = null;
	
		if (object instanceof java.util.Date) {
			Calendar cal = Calendar.getInstance();
			cal.setTime((java.util.Date) object);
			
			switch (parameter.getType()) {
				case Types.DATE:
					object = new Date(cal.getTimeInMillis());
					break;
				case Types.TIME:
					object = new Time(cal.getTimeInMillis());
					break;
				case Types.TIMESTAMP:
					object = new Timestamp(cal.getTimeInMillis());
					break;
			}
		}
		else {
			object = parameter.getValue();
		}
		
        if (object instanceof Date) {
    		statement.setDate(index, (Date) object);
        }
        else if (object instanceof Time) {
    		statement.setTime(index, (Time) object);
        }
        else if (object instanceof Timestamp) {
    		statement.setTimestamp(index, (Timestamp) object);
        }
	}
}
