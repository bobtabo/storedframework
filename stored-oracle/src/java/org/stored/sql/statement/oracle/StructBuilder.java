/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql.statement.oracle;

/* $Id: StructBuilder.java 464 2009-04-01 14:38:08Z nagashiba $ */

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

import oracle.jdbc.driver.OracleCallableStatement;
import oracle.sql.STRUCT;
import oracle.sql.StructDescriptor;

import org.stored.sql.parameter.Parameter;
import org.stored.sql.statement.StatementBuilder;
import org.stored.util.ConvertUtils;

/**
 * STRUCT型パラメータのステートメント設定を行うクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 464 $ $Date: 2009-04-01 23:38:08 +0900 (Wed, 01 Apr 2009) $
 * @since 1.0.0
 */
public class StructBuilder implements StatementBuilder {

    /**
     * {@inheritDoc}
     */
	@Override
	public void build(Connection con, CallableStatement statement, 
			int index,	Parameter parameter) throws SQLException {
		StructDescriptor desc = StructDescriptor.createDescriptor(parameter.getName(), con);
		Object[] objects = ConvertUtils.objectToArray(parameter.getValue());
		STRUCT struct = new STRUCT(desc, con, objects);
		((OracleCallableStatement) statement).setSTRUCT(index, struct);
	}
}
