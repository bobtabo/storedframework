/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql.handler;

/* $Id: PostgreSQLHandler.java 465 2009-04-01 14:43:20Z nagashiba $ */

import java.sql.CallableStatement;
import java.sql.SQLException;
import java.sql.Types;

import org.postgresql.util.PGobject;
import org.stored.sql.parameter.Parameter;
import org.stored.sql.statement.StatementBuilder;
import org.stored.sql.statement.postgresql.ArrayBuilder;
import org.stored.sql.statement.postgresql.BlobBuilder;
import org.stored.sql.statement.postgresql.ClobBuilder;
import org.stored.sql.statement.postgresql.DatetimeBuilder;
import org.stored.sql.statement.postgresql.NumberBuilder;
import org.stored.sql.statement.postgresql.PGobjectBuilder;

/**
 * MySQL固有のステートメント設定を行うクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 465 $ $Date: 2009-04-01 23:43:20 +0900 (Wed, 01 Apr 2009) $
 * @since 1.0.0.0
 */
public class PostgreSQLHandler extends BaseDatabaseHandler {
	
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
	public void setParameter(CallableStatement statement, int index, Parameter parameter) throws SQLException {
		if ((parameter.getValue() instanceof PGobject)) {
			StatementBuilder builder = new PGobjectBuilder();
			builder.build(getConnection(), statement, index, parameter);
		}
		else {
			super.setParameter(statement, index, parameter);
			return;
		}
	}
	
    /**
     * {@inheritDoc}
     */
	@Override
	protected StatementBuilder getBuilder(CallableStatement statement, int sqlType) {
		StatementBuilder result = null;
		
		switch (sqlType) {
	    	case Types.BIT:
	    	case Types.TINYINT:
	    	case Types.SMALLINT:
	    	case Types.INTEGER:
	    	case Types.BIGINT:
	    	case Types.FLOAT:
	    	case Types.REAL:
	    	case Types.DOUBLE:
	    	case Types.NUMERIC:
	    	case Types.DECIMAL:
				result = new NumberBuilder();
				break;
				
			//TODO 未確認
	    	case Types.CHAR:
//				result = new CharBuilder();
				break;
				
			//TODO 未確認
	    	case Types.VARCHAR:
	    	case Types.LONGVARCHAR:
				break;
				
			//TODO 未確認
	    	case Types.DATE:
	    	case Types.TIME:
	    	case Types.TIMESTAMP:
				result = new DatetimeBuilder();
				break;
				
			//TODO 未確認
	    	case Types.BINARY:
	    	case Types.VARBINARY:
	    	case Types.LONGVARBINARY:
				break;
				
			//TODO 未確認
	    	case Types.NULL:
				break;
				
			//TODO 未確認
	    	case Types.OTHER:
				break;
				
			//TODO 未確認
	    	case Types.JAVA_OBJECT:
				break;
				
			//TODO 未確認
	    	case Types.DISTINCT:
				break;
				
			//TODO 未確認
	    	case Types.STRUCT:
				result = new PGobjectBuilder();
				break;
				
	    	case Types.ARRAY:
				result = new ArrayBuilder();
				break;
				
			//TODO 未確認
	    	case Types.BLOB:
				result = new BlobBuilder();
				break;
				
	    	case Types.CLOB:
				result = new ClobBuilder();
				break;
				
			//TODO 未確認
	    	case Types.REF:
	    	case Types.DATALINK:
	    	case Types.BOOLEAN:
				break;
		}
		return result;
	}
}
