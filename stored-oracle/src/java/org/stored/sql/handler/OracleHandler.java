/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql.handler;

/* $Id: OracleHandler.java 464 2009-04-01 14:38:08Z nagashiba $ */

import java.sql.CallableStatement;
import java.sql.SQLData;
import java.sql.SQLException;

import oracle.jdbc.driver.OracleTypes;

import org.stored.jaxb.StoredType;
import org.stored.sql.bind.parser.OracleParameterParser;
import org.stored.sql.bind.parser.Parser;
import org.stored.sql.parameter.Parameter;
import org.stored.sql.statement.StatementBuilder;
import org.stored.sql.statement.oracle.ArrayBuilder;
import org.stored.sql.statement.oracle.BFileBuilder;
import org.stored.sql.statement.oracle.BinaryDoubleBuilder;
import org.stored.sql.statement.oracle.BinaryFloatBuilder;
import org.stored.sql.statement.oracle.BlobBuilder;
import org.stored.sql.statement.oracle.CharBuilder;
import org.stored.sql.statement.oracle.ClobBuilder;
import org.stored.sql.statement.oracle.DateBuilder;
import org.stored.sql.statement.oracle.IntervalDsBuilder;
import org.stored.sql.statement.oracle.IntervalYmBuilder;
import org.stored.sql.statement.oracle.JavaStructBuilder;
import org.stored.sql.statement.oracle.NumberBuilder;
import org.stored.sql.statement.oracle.OpaqueBuilder;
import org.stored.sql.statement.oracle.RawBuilder;
import org.stored.sql.statement.oracle.RefBuilder;
import org.stored.sql.statement.oracle.SQLDataBuilder;
import org.stored.sql.statement.oracle.StructBuilder;
import org.stored.sql.statement.oracle.TimeStampBuilder;
import org.stored.sql.statement.oracle.TimeStampLtzBuilder;
import org.stored.sql.statement.oracle.TimeStampTzBuilder;

/**
 * ORACLE固有のステートメント設定を行うクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 464 $ $Date: 2009-04-01 23:38:08 +0900 (Wed, 01 Apr 2009) $
 * @since 1.0.0
 */
public class OracleHandler extends BaseDatabaseHandler {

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
		StatementBuilder builder;
		if (parameter.getValue() == null) {
			super.setParameter(statement, index, parameter);
		}
		else if (!(parameter.getValue() instanceof SQLData)) {
			super.setParameter(statement, index, parameter);
		}
		else {
			builder = new SQLDataBuilder();
			if (builder != null) {
				builder.build(getConnection(), statement, index, parameter);
			}
			else {
				statement.setObject(index, parameter.getValue());
			}
		}
	}
	
    /**
     * {@inheritDoc}
     */
	@Override
	public Parser getParameterParser(StoredType type) {
		return new OracleParameterParser(type);
	}

    /**
     * {@inheritDoc}
     */
	@Override
	@SuppressWarnings("deprecation")
	protected StatementBuilder getBuilder(CallableStatement statement, int sqlType) {
		StatementBuilder result = null;
		
		switch (sqlType) {
			case OracleTypes.BIT:
			case OracleTypes.TINYINT:
			case OracleTypes.SMALLINT:
			case OracleTypes.INTEGER:
			case OracleTypes.BIGINT:
			case OracleTypes.FLOAT:
			case OracleTypes.REAL:
			case OracleTypes.DOUBLE:
			case OracleTypes.DECIMAL: 
			case OracleTypes.BOOLEAN:
			case OracleTypes.NUMBER:
				result = new NumberBuilder();
				break;
			
			//TODO 未確認
			case OracleTypes.CHAR:
				result = new CharBuilder();
				break;
				
			case OracleTypes.VARCHAR:
			case OracleTypes.LONGVARCHAR:
				break;
				
			case OracleTypes.DATE:
				result = new DateBuilder();
				break;
				
			case OracleTypes.TIME:
				break;
				
			case OracleTypes.TIMESTAMP:
				result = new TimeStampBuilder();
				break;
				
			case OracleTypes.TIMESTAMPNS:
				break;
				
			//TODO 未確認
			case OracleTypes.TIMESTAMPTZ:
				result = new TimeStampTzBuilder();
				break;
				
			//TODO 未確認
			case OracleTypes.TIMESTAMPLTZ:
				result = new TimeStampLtzBuilder();
				break;
				
			//TODO 未確認
			case OracleTypes.INTERVALYM:
				result = new IntervalYmBuilder();
				break;
				
			//TODO 未確認
			case OracleTypes.INTERVALDS:
				result = new IntervalDsBuilder();
				break;
				
			case OracleTypes.VARBINARY:
			case OracleTypes.LONGVARBINARY:
			case OracleTypes.ROWID:
			case OracleTypes.CURSOR:
				break;
				
			case OracleTypes.BLOB:
				result = new BlobBuilder();
				break;
				
			case OracleTypes.CLOB:
				result = new ClobBuilder();
				break;
				
			//TODO 未確認
			case OracleTypes.BFILE:
				result = new BFileBuilder();
				break;
				
			case OracleTypes.STRUCT:
				result = new StructBuilder();
				break;
				
			case OracleTypes.ARRAY:
				result = new ArrayBuilder();
				break;
				
			//TODO 未確認
			case OracleTypes.REF:
				result = new RefBuilder();
				break;
				
			case OracleTypes.OPAQUE:
				result = new OpaqueBuilder();
				break;
				
			//TODO 未確認
			case OracleTypes.JAVA_STRUCT:
				result = new JavaStructBuilder();
				break;
				
			case OracleTypes.JAVA_OBJECT:
			case OracleTypes.PLSQL_INDEX_TABLE:
				break;
				
			//TODO 未確認
			case OracleTypes.BINARY_FLOAT:
				result = new BinaryFloatBuilder();
				break;
				
			//TODO 未確認
			case OracleTypes.BINARY_DOUBLE:
				result = new BinaryDoubleBuilder();
				break;
				
			case OracleTypes.NULL:
				break;
				
			//TODO 未確認
			case OracleTypes.RAW:
				result = new RawBuilder();
				break;
				
			case OracleTypes.OTHER:
			case OracleTypes.FIXED_CHAR:
			case OracleTypes.DATALINK:
				break;
		}
		return result;
	}
}
