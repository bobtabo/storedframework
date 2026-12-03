/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql.statement.postgresql;

/* $Id: NumberBuilder.java 465 2009-04-01 14:43:20Z nagashiba $ */

import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

import org.stored.sql.parameter.Parameter;
import org.stored.sql.statement.StatementBuilder;

/**
 * 数値型パラメータのステートメント設定を行うクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 465 $ $Date: 2009-04-01 23:43:20 +0900 (Wed, 01 Apr 2009) $
 * @since 1.0.0.0
 */
public class NumberBuilder implements StatementBuilder {
	
    /**
     * {@inheritDoc}
     */
	@Override
	public void build(Connection con, CallableStatement statement, 
			int index,	Parameter parameter) throws SQLException {
		Object object = parameter.getValue();
        if (object instanceof Integer) {
    		statement.setInt(index, ((Number) object).intValue());
        }
        else if (object instanceof Long) {
    		statement.setLong(index, ((Number) object).longValue());
        }
        else if (object instanceof Float) {
    		statement.setFloat(index, ((Number) object).floatValue());
        }
        else if (object instanceof Double) {
    		statement.setDouble(index, ((Number) object).doubleValue());
        }
        else if (object instanceof BigInteger) {
        	BigInteger value = BigInteger.valueOf(((Number) object).longValue());
    		statement.setLong(index, value.longValue());
        }
        else if (object instanceof BigDecimal) {
    		BigDecimal value = new BigDecimal(((Number) object).doubleValue());
    		statement.setBigDecimal(index, value);
        }
	}
}
