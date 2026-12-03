/*
 * Stored Framework
 * 
 * Copyright (C) 2006 Satoshi Nagashiba, All Rights Reserved.
 */
package org.stored.sql.statement.oracle;

/* $Id: OpaqueBuilder.java 464 2009-04-01 14:38:08Z nagashiba $ */

import java.io.IOException;
import java.io.InputStream;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

import oracle.jdbc.driver.OracleCallableStatement;
import oracle.sql.OPAQUE;
import oracle.sql.OpaqueDescriptor;

import org.stored.sql.parameter.Parameter;
import org.stored.sql.statement.StatementBuilder;
import org.stored.util.ConvertUtils;

/**
 * OPAQUE型パラメータのステートメント設定を行うクラスです。
 * 
 * @author <a href="mailto:sato-vista@tbb.t-com.ne.jp">Satoshi Nagashiba</a>
 * @version $Revision: 464 $ $Date: 2009-04-01 23:38:08 +0900 (Wed, 01 Apr 2009) $
 * @since 1.0.0
 */
public class OpaqueBuilder implements StatementBuilder {

    /**
     * {@inheritDoc}
     */
	@Override
	public void build(Connection con, CallableStatement statement, 
			int index,	Parameter parameter) throws SQLException {
		OpaqueDescriptor desc = OpaqueDescriptor.createDescriptor(parameter.getName(), con);
		byte[] bytes = null;
		try {
			bytes = ConvertUtils.streamToBytes((InputStream) parameter.getValue());
		}
		catch (IOException e) {
			throw new SQLException(e.getMessage());
		}
		OPAQUE opaque = new OPAQUE(desc, con, bytes);
		opaque.setBytes(bytes);
		((OracleCallableStatement) statement).setOPAQUE(index, opaque);
	}
}
